package com.cms.controller;

import com.cms.dto.request.CreateCommonCodeRequest;
import com.cms.dto.request.UpdateCommonCodeRequest;
import com.cms.dto.response.ApiResponse;
import com.cms.dto.response.CommonCodeResponse;
import com.cms.dto.response.PageResponse;
import com.cms.service.CommonCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/common-codes")
@RequiredArgsConstructor
public class CommonCodeController {

    private final CommonCodeService commonCodeService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CommonCodeResponse>>> getCommonCodes(
            @PageableDefault(size = 20) Pageable pageable) {
        Page<CommonCodeResponse> codes = commonCodeService.getCommonCodes(pageable);
        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(codes)));
    }

    @GetMapping("/group/{groupCode}")
    public ResponseEntity<ApiResponse<List<CommonCodeResponse>>> getCodesByGroup(@PathVariable String groupCode) {
        List<CommonCodeResponse> codes = commonCodeService.getCodesByGroup(groupCode);
        return ResponseEntity.ok(ApiResponse.ok(codes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CommonCodeResponse>> getCommonCode(@PathVariable Long id) {
        CommonCodeResponse code = commonCodeService.getCommonCode(id);
        return ResponseEntity.ok(ApiResponse.ok(code));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CommonCodeResponse>> createCommonCode(
            @Valid @RequestBody CreateCommonCodeRequest request) {
        CommonCodeResponse code = commonCodeService.createCommonCode(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("공통코드 생성 완료", code));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CommonCodeResponse>> updateCommonCode(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCommonCodeRequest request) {
        CommonCodeResponse code = commonCodeService.updateCommonCode(id, request);
        return ResponseEntity.ok(ApiResponse.ok("공통코드 수정 완료", code));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCommonCode(@PathVariable Long id) {
        commonCodeService.deleteCommonCode(id);
        return ResponseEntity.ok(ApiResponse.ok("공통코드 삭제 완료"));
    }
}
