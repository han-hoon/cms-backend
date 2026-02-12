package com.cms.dto.response;

import com.cms.entity.PageViewCount;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@Builder
@AllArgsConstructor
public class PageViewCountResponse {

    private Long id;
    private String pageUrl;
    private LocalDate viewDate;
    private Long viewCount;

    public static PageViewCountResponse from(PageViewCount pvc) {
        return PageViewCountResponse.builder()
                .id(pvc.getId())
                .pageUrl(pvc.getPageUrl())
                .viewDate(pvc.getViewDate())
                .viewCount(pvc.getViewCount())
                .build();
    }
}
