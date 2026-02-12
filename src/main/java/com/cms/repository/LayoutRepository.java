package com.cms.repository;

import com.cms.entity.Layout;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LayoutRepository extends JpaRepository<Layout, Long> {

    Page<Layout> findByActiveTrue(Pageable pageable);

    Page<Layout> findByNameContaining(String name, Pageable pageable);
}
