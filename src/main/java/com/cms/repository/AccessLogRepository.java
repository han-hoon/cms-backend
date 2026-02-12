package com.cms.repository;

import com.cms.entity.AccessLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AccessLogRepository extends JpaRepository<AccessLog, Long> {

    Page<AccessLog> findByRequestedAtBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<AccessLog> findByUsername(String username, Pageable pageable);
}
