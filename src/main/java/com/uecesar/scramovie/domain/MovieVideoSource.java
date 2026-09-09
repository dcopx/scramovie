package com.uecesar.scramovie.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movie_video_sources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieVideoSource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    private String serverName;
    private String videoUrl;
    private String language;
    private String backDropPath;
}
