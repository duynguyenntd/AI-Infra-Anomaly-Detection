import joblib

# 1. Tải file nhị phân vào một biến object
scaler = joblib.load('ai-service/model/scaler.pkl')

# 2. In ra toàn bộ các thông số mà Scaler này đã học được
print("=== THÔNG TIN BỘ CHUẨN HÓA (MIN-MAX SCALER) ===")

# Số lượng đặc trưng (cột) mà nó đã xử lý
print("\n1. Số lượng features:", scaler.n_features_in_)

# Tên của các cột (nếu lúc fit bạn dùng DataFrame có tên cột)
if hasattr(scaler, 'feature_names_in_'):
    print("\n2. Tên các features:\n", scaler.feature_names_in_)

# Giá trị nhỏ nhất (Min) thực tế của từng cột trong tập Train
print("\n3. Giá trị Min của từng feature:\n", scaler.data_min_)

# Giá trị lớn nhất (Max) thực tế của từng cột trong tập Train
print("\n4. Giá trị Max của từng feature:\n", scaler.data_max_)

# Khoảng giá trị (Range = Max - Min)
print("\n5. Khoảng giá trị (Data Range):\n", scaler.data_range_)