package com.infra.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infra.backend.entity.Anomaly;

@Repository
public interface AnomalyRepository extends JpaRepository<Anomaly, Long> {
    //Tìm và lấy ra tất cả các cảnh báo bất thường (anomalies) thuộc về một Server cụ thể dựa vào serverId
    List<Anomaly> findByServerId(Long serverId);
    
    //Tìm và lấy ra tất cả các cảnh báo CHƯA được xử lý trên toàn bộ hệ thống
    List<Anomaly>findByIsResolvedFalse();
}
