package com.cms.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "page_view_counts", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"pageUrl", "viewDate"})
})
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class PageViewCount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String pageUrl;

    @Column(nullable = false)
    private LocalDate viewDate;

    @Column(nullable = false)
    @Builder.Default
    private Long viewCount = 0L;

    public void incrementCount() {
        this.viewCount++;
    }
}
