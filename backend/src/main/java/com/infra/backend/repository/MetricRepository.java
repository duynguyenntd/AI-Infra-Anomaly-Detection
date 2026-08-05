package com.infra.backend.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infra.backend.entity.Metric;

@Repository
public interface MetricRepository extends JpaRepository<Metric, LocalDateTime> {
    //Tìm ds metric của 1 server theo server_id
    List<Metric> findByServerId(Long serverId);

    //Tìm metric của server theo khoảng thời gian (dùng cho query TimescaleDB)
    List<Metric>findByServerIdAndTimeBetween(Long serverId, LocalDateTime start, LocalDateTime end);
}
