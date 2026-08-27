package com.uecesar.scramovie.config;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.repository.SourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final SourceRepository sourceRepository;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            if (sourceRepository.count() == 0) {
                Source cuevana = Source.builder()
                        .name("Cuevana3")
                        .baseUrl("https://cuevana3i.bio")
                        .active(true)
                        .titleSelector("h1.title")
                        .descriptionSelector(".description")
                        .thumbnailSelector("img.poster")
                        .videoUrlSelector("iframe.video-player")
                        .genresSelector(".genres")
                        .actorsSelector(".actors")
                        .build();
                sourceRepository.save(cuevana);
            }
        };
    }
}
