import psutil, time

while True:
    print({
        "cpu":     psutil.cpu_percent(interval=1),
        "ram":     psutil.virtual_memory().percent,
        "disk_r":  psutil.disk_io_counters().read_bytes,
        "net_s":   psutil.net_io_counters().bytes_sent,
        "procs":   len(psutil.pids()),
    })
    time.sleep(10)