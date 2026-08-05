package com.infra.backend.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "metrics")
@Data
public class Metric {

    @Id
    @Column(nullable = false)
    private LocalDateTime time;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "server_id", nullable = false)
    private Server server;

    @Column(name = "cpu_usage")
    private Double cpuUsage;

    @Column(name = "ram_usage")
    private Double ramUsage;

    @Column(name = "disk_io")
    private Double diskIo;

    @Column(name = "network_throughput")
    private Double networkThroughput;

    @Column(name = "process_count")
    private Integer processCount;

    // Mapping kiểu JSONB của PostgreSQL trong Hibernate  
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "raw_features", columnDefinition = "jsonb")
    private String rawFeatures;
}