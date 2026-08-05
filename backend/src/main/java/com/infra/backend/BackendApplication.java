package com.infra.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    // @Bean
    // CommandLineRunner testMetric(MetricService metricService, ServerRepository serverRepository) {
    //     return args -> {
    //         // 1. Lấy hoặc tạo 1 Server giả định để test
    //         Server server = serverRepository.findAll().stream().findFirst().orElseGet(() -> {
    //             Server s = new Server();
    //             s.setName("Test-Server-01");
    //             s.setIpAddress("192.168.1.1");
    //             s.setIsActive(true);
    //             return serverRepository.save(s);
    //         });

    //         // 2. Tạo 1 Metric dữ liệu mẫu
    //         Metric metric = new Metric();
    //         metric.setTime(LocalDateTime.now());
    //         metric.setServer(server);
    //         metric.setCpuUsage(45.5);
    //         metric.setRamUsage(60.2);
    //         metric.setDiskIo(12.3);
    //         metric.setNetworkThroughput(100.0);
    //         metric.setProcessCount(120);
    //         metric.setRawFeatures("{\"temp\": 55}");

    //         // 3. Test lưu dữ liệu
    //         Metric saved = metricService.saveMetric(metric);
    //         System.out.println("INSERT METRIC THÀNH CÔNG: " + saved.getTime());

    //         // 4. Test đọc dữ liệu từ DB
    //         var metrics = metricService.getMetricsByServerId(server.getId());
    //         System.out.println("QUERY METRIC THÀNH CÔNG! Số lượng bản ghi: " + metrics.size());
    //     };
    // }
}