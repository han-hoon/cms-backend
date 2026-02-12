package com.cms.service;

import com.cms.dto.request.CreateLayoutRequest;
import com.cms.dto.request.UpdateLayoutRequest;
import com.cms.dto.response.LayoutResponse;
import com.cms.entity.Layout;
import com.cms.exception.BusinessException;
import com.cms.exception.ErrorCode;
import com.cms.repository.LayoutRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LayoutService {

    private final LayoutRepository layoutRepository;

    public Page<LayoutResponse> getLayouts(String keyword, Pageable pageable) {
        Page<Layout> layouts;
        if (keyword != null && !keyword.isBlank()) {
            layouts = layoutRepository.findByNameContaining(keyword, pageable);
        } else {
            layouts = layoutRepository.findAll(pageable);
        }
        return layouts.map(LayoutResponse::from);
    }

    public LayoutResponse getLayout(Long id) {
        Layout layout = layoutRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.LAYOUT_NOT_FOUND));
        return LayoutResponse.from(layout);
    }

    public List<LayoutResponse> getActiveLayouts() {
        return layoutRepository.findByActiveTrue().stream()
                .map(LayoutResponse::from)
                .toList();
    }

    @Transactional
    public LayoutResponse createLayout(CreateLayoutRequest request) {
        Layout layout = Layout.builder()
                .name(request.getName())
                .description(request.getDescription())
                .htmlTemplate(request.getHtmlTemplate())
                .cssContent(request.getCssContent())
                .active(true)
                .build();

        Layout saved = layoutRepository.save(layout);
        return LayoutResponse.from(saved);
    }

    @Transactional
    public LayoutResponse updateLayout(Long id, UpdateLayoutRequest request) {
        Layout layout = layoutRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.LAYOUT_NOT_FOUND));

        if (request.getName() != null) {
            layout.setName(request.getName());
        }
        if (request.getDescription() != null) {
            layout.setDescription(request.getDescription());
        }
        if (request.getHtmlTemplate() != null) {
            layout.setHtmlTemplate(request.getHtmlTemplate());
        }
        if (request.getCssContent() != null) {
            layout.setCssContent(request.getCssContent());
        }
        if (request.getActive() != null) {
            layout.setActive(request.getActive());
        }

        return LayoutResponse.from(layout);
    }

    @Transactional
    public void deleteLayout(Long id) {
        Layout layout = layoutRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.LAYOUT_NOT_FOUND));
        layoutRepository.delete(layout);
    }
}
