import sys
import time
import logging
import requests
import psutil
from config import BACKEND_URL, SERVER_ID, INTERVAL_SECONDS

# Ép UTF-8 cho stdout trên Windows Console
if hasattr(sys.stdout, 'reconfigure'):
    sys.stdout.reconfigure(encoding='utf-8')

# Cấu hình logging với encoding='utf-8' cho FileHandler
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s [%(levelname)s] %(message)s',
    handlers=[
        logging.StreamHandler(sys.stdout),
        logging.FileHandler('agent.log', encoding='utf-8') 
    ]
)
log = logging.getLogger(__name__)


def collect_metrics():
    """Thu thập metric và format ĐÚNG camelCase theo MetricRequest Java Record"""
    cpu     = psutil.cpu_percent(interval=1)
    ram     = psutil.virtual_memory().percent
    disk_io = psutil.disk_io_counters()
    net_io  = psutil.net_io_counters()
    procs   = len(psutil.pids())

    # Tính tổng Disk IO & Network Throughput dạng MB
    total_disk_io = round((disk_io.read_bytes + disk_io.write_bytes) / 1024 / 1024, 2)
    total_network = round((net_io.bytes_sent + net_io.bytes_recv) / 1024 / 1024, 2)

    return {
        "serverId":          SERVER_ID,
        "time":              None, # Để null để Backend tự gán LocalDateTime.now()
        "cpuUsage":          cpu,
        "ramUsage":          ram,
        "diskIo":            total_disk_io,
        "networkThroughput": total_network,
        "processCount":      procs,
        "rawFeatures":       "{}"
    }


def send_metrics(payload: dict, max_retry: int = 3):
    """Gửi metric lên Backend, tự retry nếu thất bại"""
    endpoint_url = f"{BACKEND_URL}/v1/api/metrics" 

    for attempt in range(1, max_retry + 1):
        try:
            response = requests.post(
                endpoint_url,
                json=payload,
                timeout=5
            )
            # Kiểm tra cả 200 (OK) lẫn 201 (Created)
            if response.status_code in [200, 201]:
                log.info(f"Gửi OK | CPU={payload['cpuUsage']}% RAM={payload['ramUsage']}%")
                return True
            else:
                log.warning(f"Backend trả về {response.status_code} (lần {attempt})")

        except requests.exceptions.ConnectionError:
            log.error(f"Không kết nối được Backend (lần {attempt}/{max_retry})")
        except requests.exceptions.Timeout:
            log.error(f"Timeout khi gửi metric (lần {attempt}/{max_retry})")
        except Exception as e:
            log.error(f"Lỗi không xác định: {e}")

        if attempt < max_retry:
            time.sleep(2)

    log.error("Gửi thất bại sau tất cả retry — bỏ qua lần này")
    return False


def run():
    log.info(f"Agent khởi động | Server ID: {SERVER_ID} | Interval: {INTERVAL_SECONDS}s")
    log.info(f"Backend: {BACKEND_URL}")

    while True:
        start = time.time()

        try:
            metrics = collect_metrics()
            log.debug(f"Collected: {metrics}")
            send_metrics(metrics)
        except Exception as e:
            log.error(f"Lỗi vòng lặp chính: {e}")

        elapsed = time.time() - start
        sleep_time = max(0, INTERVAL_SECONDS - elapsed)
        time.sleep(sleep_time)


if __name__ == "__main__":
    run()