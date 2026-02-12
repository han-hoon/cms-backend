package com.cms.controller;

import com.cms.dto.request.CreateLayoutRequest;
import com.cms.dto.request.UpdateLayoutRequest;
import com.cms.dto.response.ApiResponse;
import com.cms.dto.response.LayoutResponse;
import com.cms.dto.response.PageResponse;
import com.cms.service.LayoutService;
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
@RequestMapping("/api/layouts")
@RequiredArgsConstructor
public class LayoutController {

    private final LayoutService layoutService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<LayoutResponse>>> getLayouts(
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<LayoutResponse> layouts = layoutService.getLayouts(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(layouts)));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<LayoutResponse>>> getActiveLayouts() {
        List<LayoutResponse> layouts = layoutService.getActiveLayouts();
        return ResponseEntity.ok(ApiResponse.ok(layouts));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LayoutResponse>> getLayout(@PathVariable Long id) {
        LayoutResponse layout = layoutService.getLayout(id);
        return ResponseEntity.ok(ApiResponse.ok(layout));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LayoutResponse>> createLayout(@Valid @RequestBody CreateLayoutRequest request) {
        LayoutResponse layout = layoutService.createLayout(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("레이아웃 생성 완료", layout));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LayoutResponse>> updateLayout(
            @PathVariable Long id,
            @Valid @RequestBody UpdateLayoutRequest request) {
        LayoutResponse layout = layoutService.updateLayout(id, request);
        return ResponseEntity.ok(ApiResponse.ok("레이아웃 수정 완료", layout));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteLayout(@PathVariable Long id) {
        layoutService.deleteLayout(id);
        return ResponseEntity.ok(ApiResponse.ok("레이아웃 삭제 완료"));
    }
}
