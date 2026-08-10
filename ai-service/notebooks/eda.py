import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

train_df = pd.read_csv('ai-service/dataset/train.csv')
test_df = pd.read_csv('ai-service/dataset/test.csv')
test_label = pd.read_csv('ai-service/dataset/test_label.csv')


print("Train shape:", train_df.shape)   # (132481, 26)
print("Test shape :", test_df.shape)    # (87841, 26)
print("Anomaly ratio:", test_label['label'].mean() * 100, "%")  # 27.76% 

FEATURE_COLS = [c for c in train_df.columns if c != 'timestamp_(min)']
print("Feature columns:", FEATURE_COLS)

#kiểm tra dl null
missing_values = train_df.isnull().sum()
print("\n Missing values in train dataset:")
print(missing_values[missing_values > 0])


#Xem thống kê mô tả của các cột dữ liệu
descript_statistics=train_df.describe()
print("\n Descriptive statistics of train dataset:")
print(descript_statistics)


#Biểu đồ phân phỗi nhãn(label)
plt.figure(figsize=(6, 4))
sns.countplot(data=test_label, x='label')
plt.title("Distribution of Labels (0: Bình thường, 1: Bất thường)")
plt.xlabel("Label")
plt.ylabel("Count")
plt.show()


#Vẽ biểu đồ features
# train_df[FEATURE_COLS].plot(figsize=(15, 30), subplots=True)
features_to_plot = FEATURE_COLS[:3] 
train_df.loc[:1000, features_to_plot].plot(figsize=(12, 6), subplots=True)
plt.suptitle('Biến động của tất cả các đặc trưng trên toàn bộ tập train', fontsize=16, y=1.0)
plt.tight_layout()
plt.show()


#Vẽ ma trận tương quan
plt.figure(figsize=(12, 10))
subset_features = FEATURE_COLS[:10]
correlation_matrix = train_df[subset_features].corr() ###
sns.heatmap(correlation_matrix, annot=True, cmap='coolwarm', fmt=".2f")
plt.title('Ma trận tương quan giữa các đặc trưng (Top 10)')
plt.show()



