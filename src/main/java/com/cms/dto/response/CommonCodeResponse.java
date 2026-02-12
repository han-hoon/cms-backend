package com.cms.dto.response;

import com.cms.entity.CommonCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class CommonCodeResponse {

    private Long id;
    private String groupCode;
    private String groupName;
    private String code;
    private String codeName;
    private String description;
    private Integer sortOrder;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static CommonCodeResponse from(CommonCode commonCode) {
        return CommonCodeResponse.builder()
                .id(commonCode.getId())
                .groupCode(commonCode.getGroupCode())
                .groupName(commonCode.getGroupName())
                .code(commonCode.getCode())
                .codeName(commonCode.getCodeName())
                .description(commonCode.getDescription())
                .sortOrder(commonCode.getSortOrder())
                .active(commonCode.getActive())
                .createdAt(commonCode.getCreatedAt())
                .updatedAt(commonCode.getUpdatedAt())
                .build();
    }
}
