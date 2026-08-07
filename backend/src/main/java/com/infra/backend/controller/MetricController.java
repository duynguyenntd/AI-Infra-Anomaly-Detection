package com.infra.backend.controller;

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
}