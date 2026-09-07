package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.domain.type.ScraperType;
import com.uecesar.scramovie.domain.User;
import com.uecesar.scramovie.repository.SourceRepository;
import com.uecesar.scramovie.repository.UserRepository;
import com.uecesar.scramovie.scheduler.ScheduledScraper;
import com.uecesar.scramovie.service.SystemService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SystemInitServiceImpl implements SystemService {

    private final SourceRepository sourceRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ScheduledScraper scraperService;

    @Transactional
    public void seedDatabase() {
        // Initialize Sources
        if (sourceRepository.count() == 0) {
            Source cuevana = Source.builder()
                    .name("Cuevana3")
                    .baseUrl("https://cuevana3i.bio")
                    .scraperType(ScraperType.CUEVANA3)
                    .active(true)
                    .titleSelector("h1.title")
                    .descriptionSelector(".description")
                    .thumbnailSelector("img.poster")
                    .videoUrlSelector("iframe.video-player")
                    .genresSelector(".genres")
                    .listItemSelector(".TPost.C")
                    .listTitleSelector(".Title")
                    .listPosterSelector(".Image img")
                    .listUrlSelector("a")
                    .listRatingSelector(".Vote")
                    .build();
            sourceRepository.save(cuevana);
        }

        // Initialize Admin User
        if (userRepository.findByUsername("admin").isEmpty()) {
            String adminHash = passwordEncoder.encode("admin");
            System.out.println("DEBUG: Generated admin password hash: " + adminHash);
            User admin = User.builder()
                    .username("admin")
                    .password(adminHash)
                    .build();
            userRepository.save(admin);
        }
    }

    @Override
    public void loadScrapingInfo() {
        scraperService.runScheduledScraping();
    }

}
