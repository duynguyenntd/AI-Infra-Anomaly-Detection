package com.infra.backend;

import java.time.LocalDateTime;
import java.util.Random;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.service.MetricService;

@SpringBootTest
@ActiveProfiles("test")
public class MetricIntegrationTests {

    @Autowired
    private MetricService metricService;

    @Test
    void testInsert100MetricsToTimescaleDB() {
        Random random = new Random();
        int successCount = 0;

        for (int i = 0; i < 100; i++) {
            // Giả lập dữ liệu ngẫu nhiên
            Double cpu = 20.0 + (70.0 * random.nextDouble());
            Double ram = 40.0 + (40.0 * random.nextDouble());
            Double diskIo = 10.0 + (50.0 * random.nextDouble());
            Double net = 100.0 + (500.0 * random.nextDouble());

            // 1. Khởi tạo record MetricRequest với đủ 8 tham số
            MetricRequest request = new MetricRequest(
                1L,                   // serverId 
                LocalDateTime.now(),  // time
                cpu,                  // cpuUsage
                ram,                  // ramUsage
                diskIo,               // diskIo
                net,                  // networkThroughput
                120,                  // processCount
                "{}"                  // rawFeatures
            );

            // 2. Gọi chính xác tên hàm createMetric trong MetricService
            MetricResponse response = metricService.createMetric(request);
            
            if (response != null) {
                successCount++;
            }
        }

        // Kiểm tra xem cả 100 bản ghi có được insert thành công không
        assertThat(successCount).isEqualTo(100);
        System.out.println("Đã ghi thành công " + successCount + " bản ghi metric vào TimescaleDB!");
    }
}