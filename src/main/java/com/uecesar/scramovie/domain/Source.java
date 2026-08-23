package com.uecesar.scramovie.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Entity
@Table(name = "sources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Source {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String baseUrl;

    @Builder.Default
    private boolean active = true;

    private String movieUrlPattern;

    // Jsoup configurations (selectors)
    private String titleSelector;
    private String videoUrlSelector;
    private String thumbnailSelector;
    private String descriptionSelector;
    private String releaseYearSelector;
    private String genresSelector;
    private String actorsSelector;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
