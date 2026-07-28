FROM python:3.10-slim

# Thiết lập thư mục làm việc trong container
WORKDIR /app

# Biến môi trường giúp Python in log trực tiếp ra console không bị buffer
ENV PYTHONUNBUFFERED=1

# Copy file định nghĩa thư viện và cài đặt
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy toàn bộ code agent vào container
COPY . .

# Khởi chạy script agent.py khi container start
CMD ["python", "agent.py"]