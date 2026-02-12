package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateComponentRequest {

    @NotBlank(message = "컴포넌트 이름은 필수입니다")
    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    @Size(max = 50, message = "카테고리는 50자 이하여야 합니다")
    private String category;

    private String description;

    @NotBlank(message = "HTML 콘텐츠는 필수입니다")
    private String htmlContent;

    private String cssContent;

    private String jsContent;
}
