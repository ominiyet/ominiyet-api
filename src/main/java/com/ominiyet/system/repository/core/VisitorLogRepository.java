package com.ominiyet.system.repository.core;

import com.ominiyet.system.entity.core.VisitorLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface VisitorLogRepository extends JpaRepository<VisitorLog, UUID> {

    List<VisitorLog> findAllByOrderByVisitedAtDesc();

    Page<VisitorLog> findAllByOrderByVisitedAtDesc(Pageable pageable);

    long countByVisitedAtAfter(LocalDateTime date);

    long countByLatitudeIsNotNullAndLongitudeIsNotNull();

    @Query("SELECT COUNT(DISTINCT v.ipAddress) FROM VisitorLog v WHERE v.ipAddress IS NOT NULL")
    long countDistinctIpAddress();
}
