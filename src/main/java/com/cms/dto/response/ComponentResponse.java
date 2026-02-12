package com.cms.dto.response;

import com.cms.entity.Component;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class ComponentResponse {

    private Long id;
    private String name;
    private String category;
    private String description;
    private String htmlContent;
    private String cssContent;
    private String jsContent;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ComponentResponse from(Component component) {
        return ComponentResponse.builder()
                .id(component.getId())
                .name(component.getName())
                .category(component.getCategory())
                .description(component.getDescription())
                .htmlContent(component.getHtmlContent())
                .cssContent(component.getCssContent())
                .jsContent(component.getJsContent())
                .active(component.getActive())
                .createdAt(component.getCreatedAt())
                .updatedAt(component.getUpdatedAt())
                .build();
    }
}
