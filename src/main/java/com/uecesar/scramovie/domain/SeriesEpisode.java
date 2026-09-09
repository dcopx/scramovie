package com.uecesar.scramovie.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.Objects;

@Entity
@Table(name = "series_episodes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeriesEpisode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "series_id", nullable = false)
    private Series series;

    private Integer seasonNumber;
    private Integer episodeNumber;
    private String title;
    private String backDropPath;
    
    @Column(nullable = false)
    private String url;
    
    private String videoUrl;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SeriesEpisode)) return false;
        SeriesEpisode that = (SeriesEpisode) o;
        return Objects.equals(url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url);
    }
}
