import os
import time
import psutil
import requests

BACKEND_URL = os.getenv("BACKEND_API_URL", "http://backend:8080/api/metrics")
INTERVAL = int(os.getenv("INTERVAL_SECONDS", "10"))
SERVER_NAME = os.getenv("SERVER_NAME", "Target-Server-Local")

def collect_metrics():
    cpu_usage = psutil.cpu_percent(interval=1)
    memory = psutil.virtual_memory()
    disk = psutil.disk_usage('/')
    
    return {
        "serverName": SERVER_NAME,
        "cpuUsage": cpu_usage,
        "memoryUsage": memory.percent,
        "diskUsage": disk.percent,
        "timestamp": int(time.time())
    }

def send_metrics():
    print(f"Starting Metric Agent for server: {SERVER_NAME}")
    while True:
        try:
            payload = collect_metrics()
            # Gửi metric sang Spring Boot Backend
            response = requests.post(BACKEND_URL, json=payload, timeout=5)
            print(f"[{time.strftime('%Y-%m-%d %H:%M:%S')}] Sent metrics: {payload} | Status: {response.status_code}")
        except Exception as e:
            # Bắt toàn bộ ngoại lệ để agent không bị die khi Backend khởi động chậm
            print(f"Cannot connect to backend ({BACKEND_URL}): {e}. Retrying in {INTERVAL}s...")
            
        time.sleep(INTERVAL)

if __name__ == "__main__":
    send_metrics()