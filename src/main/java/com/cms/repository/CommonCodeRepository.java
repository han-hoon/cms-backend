package com.cms.repository;

import com.cms.entity.CommonCode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommonCodeRepository extends JpaRepository<CommonCode, Long> {

    List<CommonCode> findByGroupCodeAndActiveTrueOrderBySortOrder(String groupCode);

    Page<CommonCode> findByGroupCode(String groupCode, Pageable pageable);

    boolean existsByGroupCodeAndCode(String groupCode, String code);
}
