package com.cms.controller;

import com.cms.dto.request.CreateComponentRequest;
import com.cms.dto.request.UpdateComponentRequest;
import com.cms.dto.response.ApiResponse;
import com.cms.dto.response.ComponentResponse;
import com.cms.dto.response.PageResponse;
import com.cms.service.ComponentService;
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
@RequestMapping("/api/components")
@RequiredArgsConstructor
public class ComponentController {

    private final ComponentService componentService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ComponentResponse>>> getComponents(
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<ComponentResponse> components = componentService.getComponents(keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(PageResponse.from(components)));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<ComponentResponse>>> getActiveComponents() {
        List<ComponentResponse> components = componentService.getActiveComponents();
        return ResponseEntity.ok(ApiResponse.ok(components));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ComponentResponse>>> getComponentsByCategory(@PathVariable String category) {
        List<ComponentResponse> components = componentService.getComponentsByCategory(category);
        return ResponseEntity.ok(ApiResponse.ok(components));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ComponentResponse>> getComponent(@PathVariable Long id) {
        ComponentResponse component = componentService.getComponent(id);
        return ResponseEntity.ok(ApiResponse.ok(component));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ComponentResponse>> createComponent(
            @Valid @RequestBody CreateComponentRequest request) {
        ComponentResponse component = componentService.createComponent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("컴포넌트 생성 완료", component));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ComponentResponse>> updateComponent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateComponentRequest request) {
        ComponentResponse component = componentService.updateComponent(id, request);
        return ResponseEntity.ok(ApiResponse.ok("컴포넌트 수정 완료", component));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteComponent(@PathVariable Long id) {
        componentService.deleteComponent(id);
        return ResponseEntity.ok(ApiResponse.ok("컴포넌트 삭제 완료"));
    }
}
