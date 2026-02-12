package com.cms.service;

import com.cms.dto.request.CreateCommonCodeRequest;
import com.cms.dto.request.UpdateCommonCodeRequest;
import com.cms.dto.response.CommonCodeResponse;
import com.cms.entity.CommonCode;
import com.cms.exception.BusinessException;
import com.cms.exception.ErrorCode;
import com.cms.repository.CommonCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommonCodeService {

    private final CommonCodeRepository commonCodeRepository;

    public Page<CommonCodeResponse> getCommonCodes(Pageable pageable) {
        return commonCodeRepository.findAll(pageable).map(CommonCodeResponse::from);
    }

    public CommonCodeResponse getCommonCode(Long id) {
        CommonCode code = commonCodeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CODE_NOT_FOUND));
        return CommonCodeResponse.from(code);
    }

    public List<CommonCodeResponse> getCodesByGroup(String groupCode) {
        return commonCodeRepository.findByGroupCodeAndActiveTrueOrderBySortOrder(groupCode).stream()
                .map(CommonCodeResponse::from)
                .toList();
    }

    @Transactional
    public CommonCodeResponse createCommonCode(CreateCommonCodeRequest request) {
        if (commonCodeRepository.existsByGroupCodeAndCode(request.getGroupCode(), request.getCode())) {
            throw new BusinessException(ErrorCode.DUPLICATE_CODE);
        }

        CommonCode code = CommonCode.builder()
                .groupCode(request.getGroupCode())
                .groupName(request.getGroupName())
                .code(request.getCode())
                .codeName(request.getCodeName())
                .description(request.getDescription())
                .sortOrder(request.getSortOrder())
                .active(true)
                .build();

        CommonCode saved = commonCodeRepository.save(code);
        return CommonCodeResponse.from(saved);
    }

    @Transactional
    public CommonCodeResponse updateCommonCode(Long id, UpdateCommonCodeRequest request) {
        CommonCode code = commonCodeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CODE_NOT_FOUND));

        if (request.getGroupName() != null) {
            code.setGroupName(request.getGroupName());
        }
        if (request.getCodeName() != null) {
            code.setCodeName(request.getCodeName());
        }
        if (request.getDescription() != null) {
            code.setDescription(request.getDescription());
        }
        if (request.getSortOrder() != null) {
            code.setSortOrder(request.getSortOrder());
        }
        if (request.getActive() != null) {
            code.setActive(request.getActive());
        }

        return CommonCodeResponse.from(code);
    }

    @Transactional
    public void deleteCommonCode(Long id) {
        CommonCode code = commonCodeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.CODE_NOT_FOUND));
        commonCodeRepository.delete(code);
    }
}
