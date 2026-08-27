package com.uecesar.scramovie.config;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.domain.User;
import com.uecesar.scramovie.repository.SourceRepository;
import com.uecesar.scramovie.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final SourceRepository sourceRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            // Initialize Sources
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

            // Initialize Admin User
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = User.builder()
                        .username("admin")
                        // Using a freshly generated BCrypt hash for "admin" password
                        .password(passwordEncoder.encode("admin"))
                        .build();
                userRepository.save(admin);
            }
        };
    }
}
