package com.cms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "layouts")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Layout extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String htmlTemplate;

    @Column(columnDefinition = "TEXT")
    private String cssContent;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
