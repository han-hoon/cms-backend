package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class CreateSiteRequest {

    @NotBlank(message = "사이트 이름은 필수입니다")
    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    private String description;

    @Size(max = 255, message = "도메인은 255자 이하여야 합니다")
    private String domain;

    @NotNull(message = "레이아웃 ID는 필수입니다")
    private Long layoutId;

    private List<SiteComponentRequest> components;

    @Getter
    @NoArgsConstructor
    public static class SiteComponentRequest {
        @NotNull(message = "컴포넌트 ID는 필수입니다")
        private Long componentId;

        @NotBlank(message = "영역은 필수입니다")
        private String region;

        private Integer sortOrder;

        private String customCss;

        private String customConfig;
    }
}
