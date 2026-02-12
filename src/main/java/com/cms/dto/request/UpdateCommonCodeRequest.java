package com.cms.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UpdateCommonCodeRequest {

    @Size(max = 100, message = "그룹명은 100자 이하여야 합니다")
    private String groupName;

    @Size(max = 100, message = "코드명은 100자 이하여야 합니다")
    private String codeName;

    private String description;

    private Integer sortOrder;

    private Boolean active;
}
