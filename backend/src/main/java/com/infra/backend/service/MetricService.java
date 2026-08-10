package com.infra.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.entity.Metric;
import com.infra.backend.entity.Server;
import com.infra.backend.mapper.MetricMapper;
import com.infra.backend.repository.MetricRepository;
import com.infra.backend.repository.ServerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true) // Tối ưu hóa truy vấn ĐỌC
public class MetricService {

    private final MetricRepository metricRepository;
    private final ServerRepository serverRepository; 
    private final MetricMapper metricMapper;

    // 1. POST /api/metrics (GHI DỮ LIỆU)
    @Transactional // Đánh dấu GHI dữ liệu riêng cho phương thức này
    public MetricResponse createMetric(MetricRequest metricRequest) {
        Server server = serverRepository.findById(metricRequest.serverId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + metricRequest.serverId()));

        Metric metric = metricMapper.toEntity(metricRequest, server);

        // Đảm bảo luôn có thời gian lưu vào DB
        if (metric.getTime() == null) {
            metric.setTime(LocalDateTime.now());
        }

        Metric savedMetric = metricRepository.save(metric);
        return metricMapper.toMetricResponse(savedMetric);
    }

    // 2. GET /api/metrics/{serverId} (Lấy 100 điểm gần nhất)
    public List<MetricResponse> getRecentMetrics(Long serverId) {
        serverRepository.findById(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));

        List<Metric> recentMetrics = metricRepository.findTop100ByServerIdOrderByTimeDesc(serverId);
        return recentMetrics.stream()
                .map(metricMapper::toMetricResponse)
                .collect(Collectors.toList());
    }

    // 3. GET /api/metrics/{serverId}/history (Lấy theo khoảng thời gian)
    public List<MetricResponse> getMetricsTimeRange(Long serverId, LocalDateTime startTime, LocalDateTime endTime) {
        serverRepository.findById(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));

        // Gọi hàm repository có OrderByTimeDesc để dữ liệu trả về xếp chuẩn theo thời gian
        List<Metric> metricsInRange = metricRepository.findByServerIdAndTimeBetweenOrderByTimeDesc(serverId, startTime, endTime);
        return metricsInRange.stream()
                .map(metricMapper::toMetricResponse)
                .collect(Collectors.toList());
    }

    // 4. GET /api/metrics/{serverId}/latest (Lấy 1 điểm mới nhất)
    public MetricResponse getLatestMetric(Long serverId) {
        serverRepository.findById(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + serverId));

        Metric latestMetric = metricRepository.findFirstByServerIdOrderByTimeDesc(serverId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Metric mới nhất cho Server với ID: " + serverId));

        return metricMapper.toMetricResponse(latestMetric);
    }
}