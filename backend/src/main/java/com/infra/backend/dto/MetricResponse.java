package com.infra.backend.dto;

import java.time.LocalDateTime;

public record MetricResponse(
    Long serverId,
    String serverName,
    LocalDateTime time,
    Double cpuUsage,
    Double ramUsage,
    Double diskIo,
    Double networkThroughput,
    Integer processCount,
    String rawFeatures
) {}