package com.cms.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // Auth
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "AUTH_001", "잘못된 인증 정보입니다"),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "AUTH_002", "유효하지 않은 토큰입니다"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "AUTH_003", "접근 권한이 없습니다"),

    // User
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER_001", "사용자를 찾을 수 없습니다"),
    DUPLICATE_USERNAME(HttpStatus.CONFLICT, "USER_002", "이미 존재하는 사용자명입니다"),

    // Layout
    LAYOUT_NOT_FOUND(HttpStatus.NOT_FOUND, "LAYOUT_001", "레이아웃을 찾을 수 없습니다"),

    // Component
    COMPONENT_NOT_FOUND(HttpStatus.NOT_FOUND, "COMPONENT_001", "컴포넌트를 찾을 수 없습니다"),

    // Site
    SITE_NOT_FOUND(HttpStatus.NOT_FOUND, "SITE_001", "사이트를 찾을 수 없습니다"),

    // Common Code
    COMMON_CODE_NOT_FOUND(HttpStatus.NOT_FOUND, "CODE_001", "공통코드를 찾을 수 없습니다"),
    DUPLICATE_CODE(HttpStatus.CONFLICT, "CODE_002", "이미 존재하는 코드입니다"),

    // General
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "GENERAL_001", "잘못된 입력값입니다"),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "GENERAL_002", "서버 내부 오류가 발생했습니다");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
