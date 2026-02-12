package com.cms.dto.response;

import com.cms.entity.Site;
import com.cms.entity.SiteComponent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class SiteResponse {

    private Long id;
    private String name;
    private String description;
    private String domain;
    private Long layoutId;
    private String layoutName;
    private Long ownerId;
    private String ownerName;
    private List<SiteComponentResponse> components;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Getter
    @Builder
    @AllArgsConstructor
    public static class SiteComponentResponse {
        private Long id;
        private Long componentId;
        private String componentName;
        private String region;
        private Integer sortOrder;
        private String customCss;
        private String customConfig;

        public static SiteComponentResponse from(SiteComponent sc) {
            return SiteComponentResponse.builder()
                    .id(sc.getId())
                    .componentId(sc.getComponent().getId())
                    .componentName(sc.getComponent().getName())
                    .region(sc.getRegion())
                    .sortOrder(sc.getSortOrder())
                    .customCss(sc.getCustomCss())
                    .customConfig(sc.getCustomConfig())
                    .build();
        }
    }

    public static SiteResponse from(Site site) {
        return SiteResponse.builder()
                .id(site.getId())
                .name(site.getName())
                .description(site.getDescription())
                .domain(site.getDomain())
                .layoutId(site.getLayout().getId())
                .layoutName(site.getLayout().getName())
                .ownerId(site.getOwner().getId())
                .ownerName(site.getOwner().getName())
                .components(site.getSiteComponents().stream()
                        .map(SiteComponentResponse::from)
                        .toList())
                .active(site.getActive())
                .createdAt(site.getCreatedAt())
                .updatedAt(site.getUpdatedAt())
                .build();
    }
}
