package com.infra.backend.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ServerRequest(
    @NotBlank(message = "Tên server không được để trống")
    String name,

    @NotBlank(message = "Địa chỉ IP không được để trống")
    String ipAddress,

    Boolean isActive,

    @NotNull(message = "ID người tạo không được để trống")
    Long addedBy,

    LocalDateTime createdAt
) {
    
}
