package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateCommonCodeRequest {

    @NotBlank(message = "그룹코드는 필수입니다")
    @Size(max = 50, message = "그룹코드는 50자 이하여야 합니다")
    private String groupCode;

    @NotBlank(message = "그룹명은 필수입니다")
    @Size(max = 100, message = "그룹명은 100자 이하여야 합니다")
    private String groupName;

    @NotBlank(message = "코드는 필수입니다")
    @Size(max = 50, message = "코드는 50자 이하여야 합니다")
    private String code;

    @NotBlank(message = "코드명은 필수입니다")
    @Size(max = 100, message = "코드명은 100자 이하여야 합니다")
    private String codeName;

    private String description;

    private Integer sortOrder;
}
