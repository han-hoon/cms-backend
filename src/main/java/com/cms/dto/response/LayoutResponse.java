package com.cms.dto.response;

import com.cms.entity.Layout;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class LayoutResponse {

    private Long id;
    private String name;
    private String description;
    private String htmlTemplate;
    private String cssContent;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static LayoutResponse from(Layout layout) {
        return LayoutResponse.builder()
                .id(layout.getId())
                .name(layout.getName())
                .description(layout.getDescription())
                .htmlTemplate(layout.getHtmlTemplate())
                .cssContent(layout.getCssContent())
                .active(layout.getActive())
                .createdAt(layout.getCreatedAt())
                .updatedAt(layout.getUpdatedAt())
                .build();
    }
}
