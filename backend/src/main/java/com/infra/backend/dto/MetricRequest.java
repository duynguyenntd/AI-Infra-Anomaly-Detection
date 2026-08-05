package com.infra.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.LocalDateTime;

public record MetricRequest(
    @NotNull(message = "Server ID không được để trống")
    Long serverId,

    LocalDateTime time,

    @NotNull(message = "CPU usage không được để trống")
    @PositiveOrZero(message = "CPU usage phải lớn hơn hoặc bằng 0")
    Double cpuUsage,

    @NotNull(message = "RAM usage không được để trống")
    @PositiveOrZero(message = "RAM usage phải lớn hơn hoặc bằng 0")
    Double ramUsage,

    @PositiveOrZero(message = "Disk IO phải lớn hơn hoặc bằng 0")
    Double diskIo,

    @PositiveOrZero(message = "Network throughput phải lớn hơn hoặc bằng 0")
    Double networkThroughput,

    Integer processCount,

    String rawFeatures
) {}