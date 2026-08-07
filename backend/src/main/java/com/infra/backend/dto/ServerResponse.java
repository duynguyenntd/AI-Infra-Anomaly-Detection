package com.infra.backend.dto;

import java.time.LocalDateTime;

public record ServerResponse(
    Long id,
    String name,
    String ipAddress,
    Boolean isActive,
    Long addedBy,
    LocalDateTime createdAt
) {
    
} 
