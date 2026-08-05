package com.infra.backend.service;

import org.springframework.stereotype.Service;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.entity.Metric;
import com.infra.backend.entity.Server;
import com.infra.backend.mapper.MetricMapper;
import com.infra.backend.repository.MetricRepository;
import com.infra.backend.repository.ServerRepository; // Thêm import này

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MetricService {
    private final MetricRepository metricRepository;
    private final ServerRepository serverRepository; // 1. Inject thêm ServerRepository
    private final MetricMapper metricMapper;

    public MetricResponse createMetric(MetricRequest dto) {
        // 1. Kiểm tra Server có tồn tại trong DB không (lưu ý dùng record getter: dto.serverId())
        Server server = serverRepository.findById(dto.serverId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Server với ID: " + dto.serverId()));

        // 2. Chuyển DTO -> Entity thông qua Mapper
        Metric metric = metricMapper.toEntity(dto, server);

        // 3. Lưu vào Database
        Metric savedMetric = metricRepository.save(metric);

        // 4. Chuyển Entity -> Response DTO để trả về (đổi toResponse thành toMetricResponse)
        return metricMapper.toMetricResponse(savedMetric);
    }
}