package com.cms.repository;

import com.cms.entity.PageViewCount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PageViewCountRepository extends JpaRepository<PageViewCount, Long> {

    Optional<PageViewCount> findByPageUrlAndViewDate(String pageUrl, LocalDate viewDate);

    List<PageViewCount> findByViewDateBetweenOrderByViewCountDesc(LocalDate start, LocalDate end);

    List<PageViewCount> findByPageUrlAndViewDateBetween(String pageUrl, LocalDate start, LocalDate end);
}
