package com.cms.service;

import com.cms.dto.request.CreateSiteRequest;
import com.cms.dto.request.UpdateSiteRequest;
import com.cms.dto.response.SiteResponse;
import com.cms.entity.*;
import com.cms.exception.BusinessException;
import com.cms.exception.ErrorCode;
import com.cms.repository.*;
import com.cms.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SiteService {

    private final SiteRepository siteRepository;
    private final LayoutRepository layoutRepository;
    private final ComponentRepository componentRepository;
    private final UserRepository userRepository;

    public Page<SiteResponse> getSites(String keyword, Pageable pageable) {
        Page<Site> sites;
        if (keyword != null && !keyword.isBlank()) {
            sites = siteRepository.findByNameContaining(keyword, pageable);
        } else {
            sites = siteRepository.findAll(pageable);
        }
        return sites.map(SiteResponse::from);
    }

    public Page<SiteResponse> getMySites(Pageable pageable) {
        CustomUserDetails userDetails = getCurrentUser();
        Page<Site> sites = siteRepository.findByOwnerId(userDetails.getId(), pageable);
        return sites.map(SiteResponse::from);
    }

    public SiteResponse getSite(Long id) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.SITE_NOT_FOUND));
        return SiteResponse.from(site);
    }

    @Transactional
    public SiteResponse createSite(CreateSiteRequest request) {
        Layout layout = layoutRepository.findById(request.getLayoutId())
                .orElseThrow(() -> new BusinessException(ErrorCode.LAYOUT_NOT_FOUND));

        CustomUserDetails userDetails = getCurrentUser();
        User owner = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Site site = Site.builder()
                .name(request.getName())
                .description(request.getDescription())
                .domain(request.getDomain())
                .layout(layout)
                .owner(owner)
                .active(true)
                .build();

        if (request.getComponents() != null) {
            for (CreateSiteRequest.SiteComponentRequest compReq : request.getComponents()) {
                Component component = componentRepository.findById(compReq.getComponentId())
                        .orElseThrow(() -> new BusinessException(ErrorCode.COMPONENT_NOT_FOUND));

                SiteComponent siteComponent = SiteComponent.builder()
                        .site(site)
                        .component(component)
                        .region(compReq.getRegion())
                        .sortOrder(compReq.getSortOrder())
                        .customCss(compReq.getCustomCss())
                        .customConfig(compReq.getCustomConfig())
                        .build();

                site.getSiteComponents().add(siteComponent);
            }
        }

        Site saved = siteRepository.save(site);
        return SiteResponse.from(saved);
    }

    @Transactional
    public SiteResponse updateSite(Long id, UpdateSiteRequest request) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.SITE_NOT_FOUND));

        if (request.getName() != null) {
            site.setName(request.getName());
        }
        if (request.getDescription() != null) {
            site.setDescription(request.getDescription());
        }
        if (request.getDomain() != null) {
            site.setDomain(request.getDomain());
        }
        if (request.getActive() != null) {
            site.setActive(request.getActive());
        }
        if (request.getLayoutId() != null) {
            Layout layout = layoutRepository.findById(request.getLayoutId())
                    .orElseThrow(() -> new BusinessException(ErrorCode.LAYOUT_NOT_FOUND));
            site.setLayout(layout);
        }
        if (request.getComponents() != null) {
            site.getSiteComponents().clear();
            for (CreateSiteRequest.SiteComponentRequest compReq : request.getComponents()) {
                Component component = componentRepository.findById(compReq.getComponentId())
                        .orElseThrow(() -> new BusinessException(ErrorCode.COMPONENT_NOT_FOUND));

                SiteComponent siteComponent = SiteComponent.builder()
                        .site(site)
                        .component(component)
                        .region(compReq.getRegion())
                        .sortOrder(compReq.getSortOrder())
                        .customCss(compReq.getCustomCss())
                        .customConfig(compReq.getCustomConfig())
                        .build();

                site.getSiteComponents().add(siteComponent);
            }
        }

        return SiteResponse.from(site);
    }

    @Transactional
    public void deleteSite(Long id) {
        Site site = siteRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.SITE_NOT_FOUND));
        siteRepository.delete(site);
    }

    private CustomUserDetails getCurrentUser() {
        return (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }
}
