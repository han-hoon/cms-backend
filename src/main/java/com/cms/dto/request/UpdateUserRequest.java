package com.cms.dto.request;

import com.cms.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UpdateUserRequest {

    @Size(min = 4, max = 100, message = "비밀번호는 4~100자여야 합니다")
    private String password;

    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    @Email(message = "올바른 이메일 형식이어야 합니다")
    private String email;

    private UserRole role;

    private Boolean active;
}
