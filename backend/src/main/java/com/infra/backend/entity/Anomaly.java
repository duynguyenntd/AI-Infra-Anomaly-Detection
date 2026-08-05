package com.infra.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "anomalies")
@Data
public class Anomaly {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime time;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "server_id", nullable = false)
    private Server server;

    @Column(nullable = false)
    private String severity; // Ví dụ: 'CRITICAL', 'WARNING', 'INFO'

    @Column(name = "ai_score")
    private Double aiScore;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "metric_snapshot", columnDefinition = "jsonb")
    private String metricSnapshot;

    @Column(name = "is_resolved")
    private Boolean isResolved = false;

    @Column(name = "resolved_at")
    private LocalDateTime resolvedAt;
}