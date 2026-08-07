package com.infra.backend.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.entity.Metric;
import com.infra.backend.entity.Server;

@Component
public class MetricMapper {

    // 1. Chuyển từ MetricRequest metricRequest sang Entity để lưu DB
    public Metric toEntity(MetricRequest metricRequest, Server server) {
        if (metricRequest == null) {
            return null;
        }

        Metric metric = new Metric();
        metric.setServer(server);
        // Nếu agent không gửi time, tự động lấy thời gian hiện tại
        metric.setTime(metricRequest.time() != null ? metricRequest.time() : LocalDateTime.now());
        metric.setCpuUsage(metricRequest.cpuUsage());
        metric.setRamUsage(metricRequest.ramUsage());
        metric.setDiskIo(metricRequest.diskIo());
        metric.setNetworkThroughput(metricRequest.networkThroughput());
        metric.setProcessCount(metricRequest.processCount());
        metric.setRawFeatures(metricRequest.rawFeatures());

        return metric;
    }

    // 2. Chuyển từ Entity sang MetricResponse metricRequest để trả về Client
    public MetricResponse toMetricResponse(Metric metric) {
        // 1. Check null đối tượng metric truyền vào
        if (metric == null) {
            return null;
        }

        // 2. An toàn khi lấy dữ liệu từ quan hệ Server
        Long serverId = (metric.getServer() != null) ? metric.getServer().getId() : null;
        String serverName = (metric.getServer() != null) ? metric.getServer().getName() : null;

        return new MetricResponse(
            serverId,
            serverName,
            metric.getTime(),
            metric.getCpuUsage(),
            metric.getRamUsage(),
            metric.getDiskIo(),
            metric.getNetworkThroughput(),
            metric.getProcessCount(),
            metric.getRawFeatures()
        );
    }
}