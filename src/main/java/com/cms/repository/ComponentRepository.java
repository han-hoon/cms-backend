package com.cms.repository;

import com.cms.entity.Component;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComponentRepository extends JpaRepository<Component, Long> {

    Page<Component> findByActiveTrue(Pageable pageable);

    Page<Component> findByCategory(String category, Pageable pageable);

    Page<Component> findByNameContaining(String name, Pageable pageable);

    List<Component> findByCategory(String category);
}
