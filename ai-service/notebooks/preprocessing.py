import pandas as pd
import numpy as np
from sklearn.preprocessing import MinMaxScaler
import joblib
import os

# =====================================================================
# 1. CẤU HÌNH THÔNG SỐ VÀ ĐƯỜNG DẪN
# =====================================================================
DATA_DIR = 'ai-service/dataset'
PROCESSED_DIR = 'ai-service/dataset/processed'
MODEL_DIR = 'ai-service/model'
WINDOW_SIZE = 30

# Đảm bảo các thư mục đầu ra đã tồn tại
os.makedirs(PROCESSED_DIR, exist_ok=True)
os.makedirs(MODEL_DIR, exist_ok=True)


print(" BẮT ĐẦU QUÁ TRÌNH TIỀN XỬ LÝ DỮ LIỆU")


# =====================================================================
# 2. ĐỌC DỮ LIỆU
# =====================================================================
train_df = pd.read_csv(f'{DATA_DIR}/train.csv')
test_df = pd.read_csv(f'{DATA_DIR}/test.csv')
test_label = pd.read_csv(f'{DATA_DIR}/test_label.csv')

print("\n[INFO] Đọc dữ liệu thành công:")
print(f" - Train shape: {train_df.shape}")  
print(f" - Test shape : {test_df.shape}")    
print(f" - Anomaly ratio (gốc): {test_label['label'].mean() * 100:.2f}%")  

# Lấy danh sách các cột đặc trưng (bỏ cột thời gian)
FEATURE_COLS = [c for c in train_df.columns if c != 'timestamp_(min)']


# =====================================================================
# 3. LÀM SẠCH DỮ LIỆU (XỬ LÝ NULL)
# =====================================================================
print("\n[INFO] Đang xử lý giá trị Null...")
# Dùng ffill (lấp bằng phút trước) và bfill (lấp cho dòng đầu tiên)
train_df[FEATURE_COLS] = train_df[FEATURE_COLS].ffill().bfill()
print(f" - Tổng số Null sau khi lấp đầy: {train_df[FEATURE_COLS].isnull().sum().sum()}")


# =====================================================================
# 4. CHUẨN HÓA DỮ LIỆU (MIN-MAX SCALER)
# =====================================================================
print("\n[INFO] Đang chuẩn hóa dữ liệu...")
scaler = MinMaxScaler()
X_train_scaled = scaler.fit_transform(train_df[FEATURE_COLS])   # fit + transform
X_test_scaled  = scaler.transform(test_df[FEATURE_COLS])        # chỉ transform


# =====================================================================
# 5. TẠO CỬA SỔ TRƯỢT (SLIDING WINDOW) & TRÍCH XUẤT ĐẶC TRƯNG
# =====================================================================
print("\n[INFO] Đang cắt cửa sổ trượt và tính toán đặc trưng...")

def extract_stat_features(X, window_size):
    """Tính mean, std, min, max cho mỗi cửa sổ → (n_samples, 100 features)"""
    results = []
    for i in range(len(X) - window_size + 1):
        w = X[i : i + window_size]
        stats = np.concatenate([
            w.mean(axis=0),
            w.std(axis=0),
            w.min(axis=0),
            w.max(axis=0),
        ])
        results.append(stats)
    return np.array(results)

# Áp dụng cho tập Train và Test
X_train_feat = extract_stat_features(X_train_scaled, WINDOW_SIZE)
X_test_feat  = extract_stat_features(X_test_scaled,  WINDOW_SIZE)

# Xử lý nhãn Test: lấy nhãn của timestep CUỐI CÙNG trong mỗi cửa sổ
y_test_raw  = test_label['label'].values
y_test_feat = y_test_raw[WINDOW_SIZE - 1:]   

# Tạo nhãn Train: Giả định toàn bộ hệ thống bình thường (Label = 0)
y_train_feat = np.zeros(len(X_train_feat), dtype=int)


# =====================================================================
# 6. KIỂM TRA TOÀN VẸN DỮ LIỆU (SANITY CHECK)
# =====================================================================
print("\n[INFO] Đang kiểm tra toàn vẹn dữ liệu (Sanity Check)...")

# 6.1. Kiểm tra NaN
so_luong_nan_train = np.isnan(X_train_feat).sum()
if so_luong_nan_train > 0:
    raise ValueError(f"CẢNH BÁO: X_train_feat chứa {so_luong_nan_train} giá trị NaN!")

so_luong_nan_test = np.isnan(X_test_feat).sum()
if so_luong_nan_test > 0:
    raise ValueError(f"CẢNH BÁO: X_test_feat chứa {so_luong_nan_test} giá trị NaN!")

# 6.2. Kiểm tra độ khớp số lượng sample
if X_test_feat.shape[0] != y_test_feat.shape[0]:
    raise ValueError("CẢNH BÁO: Số lượng mẫu của X_test_feat và y_test_feat KHÔNG KHỚP!")

# 6.3. Kiểm tra nhãn hợp lệ
if not set(np.unique(y_test_feat)).issubset({0, 1}):
    raise ValueError("CẢNH BÁO: y_test_feat chứa nhãn lạ (khác 0 và 1)!")

print("Dữ liệu hoàn toàn sạch sẽ và đạt chuẩn!")
print(f"   - Số mẫu Train : {len(X_train_feat):,} | Shape: {X_train_feat.shape}")
print(f"   - Số mẫu Test  : {len(X_test_feat):,} | Shape: {X_test_feat.shape}")
print(f"   - Tỷ lệ bất thường (Test): {y_test_feat.mean()*100:.2f}%")


# =====================================================================
# 7. ĐÓNG GÓI VÀ LƯU KẾT QUẢ VÀO Ổ CỨNG
# =====================================================================
print("\n[INFO] Đang tiến hành lưu file...")

# Lưu các mảng Numpy (Data)
np.save(f'{PROCESSED_DIR}/X_train.npy', X_train_feat)
np.save(f'{PROCESSED_DIR}/y_train.npy', y_train_feat)
np.save(f'{PROCESSED_DIR}/X_test.npy',  X_test_feat)
np.save(f'{PROCESSED_DIR}/y_test.npy',  y_test_feat)
print(f"Đã lưu tập dữ liệu dạng .npy tại: {PROCESSED_DIR}")

# Đóng gói Pipeline cấu hình
pipeline_config = {
    'scaler': scaler,              
    'window_size': WINDOW_SIZE,    
    'feature_cols': FEATURE_COLS,  
    'n_stat_features': X_train_feat.shape[1] 
}

joblib.dump(scaler, f'{MODEL_DIR}/scaler.pkl')
joblib.dump(pipeline_config, f'{MODEL_DIR}/preprocessing_pipeline.pkl')
print(f"Đã lưu file scaler và pipeline tại: {MODEL_DIR}")


print(" HOÀN TẤT TIỀN XỬ LÝ!")
