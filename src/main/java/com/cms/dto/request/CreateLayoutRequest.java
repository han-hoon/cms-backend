package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateLayoutRequest {

    @NotBlank(message = "레이아웃 이름은 필수입니다")
    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    private String description;

    @NotBlank(message = "HTML 템플릿은 필수입니다")
    private String htmlTemplate;

    private String cssContent;
}
