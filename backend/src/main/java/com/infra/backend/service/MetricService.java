package com.infra.backend.service;

import org.springframework.stereotype.Service;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.entity.Metric;
import com.infra.backend.entity.Server;
import com.infra.backend.mapper.MetricMapper;
import com.infra.backend.repository.MetricRepository;
import com.infra.backend.repository.ServerRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetricService {
    private final MetricRepository metricRepository;
    private final ServerRepository serverRepository; 
    private final MetricMapper metricMapper;

    @Transactional
    public MetricResponse createMetric(MetricRequest metricRequest) {
        // 1. Kiểm tra Server có tồn tại trong DB không (lưu ý dùng record getter: metricRequest.serverId())
        Server server = serverRepository.findById(metricRequest.serverId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + metricRequest.serverId()));

        // 2. Chuyển metricRequest -> Entity thông qua Mapper
        Metric metric = metricMapper.toEntity(metricRequest, server);

        // 3. Lưu vào Database
        Metric savedMetric = metricRepository.save(metric);

        // 4. Chuyển Entity -> Response metricRequest để trả về (đổi toResponse thành toMetricResponse)
        return metricMapper.toMetricResponse(savedMetric);
    }
}