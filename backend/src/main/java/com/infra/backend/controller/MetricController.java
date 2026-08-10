package com.infra.backend.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infra.backend.dto.MetricRequest;
import com.infra.backend.dto.MetricResponse;
import com.infra.backend.service.MetricService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("v1/api/metrics")
@RequiredArgsConstructor
public class MetricController {

    private final MetricService metricService;

    @PostMapping
    public ResponseEntity<MetricResponse> receiveMetric(@Valid @RequestBody MetricRequest dto) {
        MetricResponse response = metricService.createMetric(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("{serverId}")
    public ResponseEntity<List<MetricResponse>> getMetricsByServerId(@PathVariable Long serverId) {
        List<MetricResponse> responses = metricService.getRecentMetrics(serverId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("{serverId}/latest")
    public ResponseEntity<MetricResponse> getLatestMetric(@PathVariable Long serverId) {
        MetricResponse response = metricService.getLatestMetric(serverId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("{serverId}/history")
    public ResponseEntity<List<MetricResponse>> getMetricsTimeRange(
            @PathVariable Long serverId,
            @RequestParam("startTime") LocalDateTime startTime,
            @RequestParam("endTime") LocalDateTime endTime) {
        List<MetricResponse> responses = metricService.getMetricsTimeRange(serverId, startTime, endTime);
        return ResponseEntity.ok(responses);
    }
    

}