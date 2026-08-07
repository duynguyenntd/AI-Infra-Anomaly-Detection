package com.infra.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infra.backend.entity.Server;
import java.util.Optional;

@Repository
public interface ServerRepository extends JpaRepository<Server, Long> {
    //Tìm các server do 1 user thêm vào
    List<Server>findByAddedById(Long userId);

    //lấy tất cả các server đang active
    List<Server> findByIsActiveTrue();

    //Lấy chi tiết 1 server theo id
    Optional<Server> findByIdAndIsActiveTrue(Long serverId);
    
}
 