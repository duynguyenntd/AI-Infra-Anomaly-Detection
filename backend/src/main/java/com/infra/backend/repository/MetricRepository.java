package com.infra.backend.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infra.backend.entity.Metric;

@Repository
public interface MetricRepository extends JpaRepository<Metric, LocalDateTime> {

    //Lấy 100 điểm gần nhất (GET /api/metrics/{serverId})
    List<Metric> findTop100ByServerIdOrderByTimeDesc(Long serverId);


    //API: GET /api/metrics/{serverId}/history
    //Tìm metric của server theo khoảng thời gian (dùng cho query TimescaleDB)
    List<Metric>findByServerIdAndTimeBetweenOrderByTimeDesc(Long serverId, LocalDateTime start, LocalDateTime end);

    
    //Lấy 1 điểm mới nhất (GET /api/metrics/{serverId}/latest)
    Optional<Metric> findFirstByServerIdOrderByTimeDesc(Long serverId); 
}
