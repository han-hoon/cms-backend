package com.cms.service;

import com.cms.dto.response.AccessLogResponse;
import com.cms.repository.AccessLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AccessLogService {

    private final AccessLogRepository accessLogRepository;

    public Page<AccessLogResponse> getLogs(Pageable pageable) {
        return accessLogRepository.findAll(pageable).map(AccessLogResponse::from);
    }

    public Page<AccessLogResponse> getLogsByDateRange(LocalDateTime start, LocalDateTime end, Pageable pageable) {
        return accessLogRepository.findByRequestedAtBetween(start, end, pageable)
                .map(AccessLogResponse::from);
    }

    public Page<AccessLogResponse> getLogsByUsername(String username, Pageable pageable) {
        return accessLogRepository.findByUsername(username, pageable)
                .map(AccessLogResponse::from);
    }
}
