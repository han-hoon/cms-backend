package com.cms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "components")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Component extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 50)
    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String htmlContent;

    @Column(columnDefinition = "TEXT")
    private String cssContent;

    @Column(columnDefinition = "TEXT")
    private String jsContent;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
