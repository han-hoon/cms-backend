package com.cms.dto.response;

import com.cms.entity.AccessLog;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class AccessLogResponse {

    private Long id;
    private String username;
    private String requestUrl;
    private String httpMethod;
    private String ipAddress;
    private String userAgent;
    private Integer responseStatus;
    private LocalDateTime requestedAt;

    public static AccessLogResponse from(AccessLog log) {
        return AccessLogResponse.builder()
                .id(log.getId())
                .username(log.getUsername())
                .requestUrl(log.getRequestUrl())
                .httpMethod(log.getHttpMethod())
                .ipAddress(log.getIpAddress())
                .userAgent(log.getUserAgent())
                .responseStatus(log.getResponseStatus())
                .requestedAt(log.getRequestedAt())
                .build();
    }
}
