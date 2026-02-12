package com.cms.service;

import com.cms.dto.request.CreateComponentRequest;
import com.cms.dto.request.UpdateComponentRequest;
import com.cms.dto.response.ComponentResponse;
import com.cms.entity.Component;
import com.cms.exception.BusinessException;
import com.cms.exception.ErrorCode;
import com.cms.repository.ComponentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ComponentService {

    private final ComponentRepository componentRepository;

    public Page<ComponentResponse> getComponents(String keyword, Pageable pageable) {
        Page<Component> components;
        if (keyword != null && !keyword.isBlank()) {
            components = componentRepository.findByNameContaining(keyword, pageable);
        } else {
            components = componentRepository.findAll(pageable);
        }
        return components.map(ComponentResponse::from);
    }

    public ComponentResponse getComponent(Long id) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMPONENT_NOT_FOUND));
        return ComponentResponse.from(component);
    }

    public List<ComponentResponse> getComponentsByCategory(String category) {
        return componentRepository.findByCategory(category).stream()
                .map(ComponentResponse::from)
                .toList();
    }

    public List<ComponentResponse> getActiveComponents() {
        return componentRepository.findByActiveTrue().stream()
                .map(ComponentResponse::from)
                .toList();
    }

    @Transactional
    public ComponentResponse createComponent(CreateComponentRequest request) {
        Component component = Component.builder()
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .htmlContent(request.getHtmlContent())
                .cssContent(request.getCssContent())
                .jsContent(request.getJsContent())
                .active(true)
                .build();

        Component saved = componentRepository.save(component);
        return ComponentResponse.from(saved);
    }

    @Transactional
    public ComponentResponse updateComponent(Long id, UpdateComponentRequest request) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMPONENT_NOT_FOUND));

        if (request.getName() != null) {
            component.setName(request.getName());
        }
        if (request.getCategory() != null) {
            component.setCategory(request.getCategory());
        }
        if (request.getDescription() != null) {
            component.setDescription(request.getDescription());
        }
        if (request.getHtmlContent() != null) {
            component.setHtmlContent(request.getHtmlContent());
        }
        if (request.getCssContent() != null) {
            component.setCssContent(request.getCssContent());
        }
        if (request.getJsContent() != null) {
            component.setJsContent(request.getJsContent());
        }
        if (request.getActive() != null) {
            component.setActive(request.getActive());
        }

        return ComponentResponse.from(component);
    }

    @Transactional
    public void deleteComponent(Long id) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.COMPONENT_NOT_FOUND));
        componentRepository.delete(component);
    }
}
