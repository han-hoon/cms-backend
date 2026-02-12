package com.cms.controller;

import com.cms.dto.response.AccessLogResponse;
import com.cms.dto.response.ApiResponse;
import com.cms.dto.response.PageResponse;
import com.cms.dto.response.PageViewCountResponse;
import com.cms.service.AccessLogService;
import com.cms.service.PageViewCountService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogController {

    private final AccessLogService accessLogService;
    private final PageViewCountService pageViewCountService;

    @GetMapping("/access")
    public ResponseEntity<ApiResponse<PageResponse<AccessLogResponse>>> getAccessLogs(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String username,
            @PageableDefault(size = 20) Pageable pageable) {

        Page<AccessLogResponse> logs;
        if (username != null && !username.isBlank()) {
            logs = accessLogService.getLogsByUsername(username, pageable);
        } else if (startDate != null && endDate != null) {
            LocalDateTime start = startDate.atStartOfDay();
            LocalDateTime end = endDate.atTime(LocalTime.MAX);
            logs = accessLogService.getLogsByDateRange(start, end, pageable);
        } else {
            logs = accessLogService.getLogs(pageable);
        }

        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(logs)));
    }

    @GetMapping("/page-views")
    public ResponseEntity<ApiResponse<List<PageViewCountResponse>>> getPageViews(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) String pageUrl) {

        List<PageViewCountResponse> views;
        if (pageUrl != null && !pageUrl.isBlank()) {
            views = pageViewCountService.getPageViews(pageUrl, startDate, endDate);
        } else {
            views = pageViewCountService.getTopPages(startDate, endDate);
        }

        return ResponseEntity.ok(ApiResponse.ok(views));
    }
}
