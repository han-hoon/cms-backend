package com.cms.repository;

import com.cms.entity.SiteComponent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SiteComponentRepository extends JpaRepository<SiteComponent, Long> {

    List<SiteComponent> findBySiteIdOrderBySortOrder(Long siteId);

    List<SiteComponent> findBySiteIdAndRegionOrderBySortOrder(Long siteId, String region);

    void deleteBySiteId(Long siteId);
}
