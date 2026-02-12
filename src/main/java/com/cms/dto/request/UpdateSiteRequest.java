package com.cms.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class UpdateSiteRequest {

    @Size(max = 100, message = "이름은 100자 이하여야 합니다")
    private String name;

    private String description;

    @Size(max = 255, message = "도메인은 255자 이하여야 합니다")
    private String domain;

    private Long layoutId;

    private List<CreateSiteRequest.SiteComponentRequest> components;

    private Boolean active;
}
