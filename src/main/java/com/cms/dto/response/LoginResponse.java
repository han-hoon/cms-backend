package com.cms.dto.response;

import com.cms.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String username;
    private String name;
    private UserRole role;
}
