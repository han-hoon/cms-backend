package com.cms.util;

import com.cms.entity.AccessLog;
import com.cms.repository.AccessLogRepository;
import com.cms.service.PageViewCountService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class AccessLogInterceptor implements HandlerInterceptor {

    private final AccessLogRepository accessLogRepository;
    private final PageViewCountService pageViewCountService;

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        try {
            String username = getUsername();
            String requestUrl = request.getRequestURI();
            String httpMethod = request.getMethod();
            String ipAddress = getClientIp(request);
            String userAgent = request.getHeader("User-Agent");
            int responseStatus = response.getStatus();

            AccessLog accessLog = AccessLog.builder()
                    .username(username)
                    .requestUrl(requestUrl)
                    .httpMethod(httpMethod)
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .responseStatus(responseStatus)
                    .requestedAt(LocalDateTime.now())
                    .build();

            accessLogRepository.save(accessLog);

            if ("GET".equalsIgnoreCase(httpMethod)) {
                pageViewCountService.incrementPageView(requestUrl);
            }
        } catch (Exception e) {
            log.warn("Failed to save access log: {}", e.getMessage());
        }
    }

    private String getUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal())) {
            return authentication.getName();
        }
        return "anonymous";
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isBlank()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
