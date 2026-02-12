package com.cms.controller;

import com.cms.dto.request.CreateSiteRequest;
import com.cms.dto.request.UpdateSiteRequest;
import com.cms.dto.response.ApiResponse;
import com.cms.dto.response.PageResponse;
import com.cms.dto.response.SiteResponse;
import com.cms.service.SiteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<SiteResponse>>> getSites(
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<SiteResponse> sites = siteService.getSites(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(sites)));
    }

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<PageResponse<SiteResponse>>> getMySites(
            @PageableDefault(size = 20) Pageable pageable) {
        Page<SiteResponse> sites = siteService.getMySites(pageable);
        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(sites)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SiteResponse>> getSite(@PathVariable Long id) {
        SiteResponse site = siteService.getSite(id);
        return ResponseEntity.ok(ApiResponse.ok(site));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SiteResponse>> createSite(@Valid @RequestBody CreateSiteRequest request) {
        SiteResponse site = siteService.createSite(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("사이트 생성 완료", site));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SiteResponse>> updateSite(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSiteRequest request) {
        SiteResponse site = siteService.updateSite(id, request);
        return ResponseEntity.ok(ApiResponse.ok("사이트 수정 완료", site));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSite(@PathVariable Long id) {
        siteService.deleteSite(id);
        return ResponseEntity.ok(ApiResponse.ok("사이트 삭제 완료"));
    }
}
