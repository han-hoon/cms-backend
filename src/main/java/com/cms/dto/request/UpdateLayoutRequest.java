package com.cms.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UpdateLayoutRequest {

    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    private String description;

    private String htmlTemplate;

    private String cssContent;

    private Boolean active;
}
