package com.cms.service;

import com.cms.dto.response.PageViewCountResponse;
import com.cms.entity.PageViewCount;
import com.cms.repository.PageViewCountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PageViewCountService {

    private final PageViewCountRepository pageViewCountRepository;

    @Transactional
    public void incrementPageView(String pageUrl) {
        LocalDate today = LocalDate.now();
        PageViewCount pageViewCount = pageViewCountRepository.findByPageUrlAndViewDate(pageUrl, today)
                .orElseGet(() -> {
                    PageViewCount newCount = PageViewCount.builder()
                            .pageUrl(pageUrl)
                            .viewDate(today)
                            .viewCount(0L)
                            .build();
                    return pageViewCountRepository.save(newCount);
                });
        pageViewCount.incrementCount();
    }

    public List<PageViewCountResponse> getTopPages(LocalDate start, LocalDate end) {
        return pageViewCountRepository.findByViewDateBetweenOrderByViewCountDesc(start, end).stream()
                .map(PageViewCountResponse::from)
                .toList();
    }

    public List<PageViewCountResponse> getPageViews(String pageUrl, LocalDate start, LocalDate end) {
        return pageViewCountRepository.findByPageUrlAndViewDateBetween(pageUrl, start, end).stream()
                .map(PageViewCountResponse::from)
                .toList();
    }
}
