package com.cms.repository;

import com.cms.entity.Site;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteRepository extends JpaRepository<Site, Long> {

    Page<Site> findByOwnerId(Long ownerId, Pageable pageable);

    Page<Site> findByNameContaining(String name, Pageable pageable);

    Page<Site> findByActiveTrue(Pageable pageable);
}
