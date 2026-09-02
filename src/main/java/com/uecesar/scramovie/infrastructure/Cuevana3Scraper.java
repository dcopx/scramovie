package com.uecesar.scramovie.infrastructure;

import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.domain.type.ContentType;
import com.uecesar.scramovie.domain.type.ScraperType;
import com.uecesar.scramovie.dto.content.HomeContentDTO;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Cuevana3Scraper implements MovieScraper {

    @Override
    public boolean supports(Source source) {
        return ScraperType.CUEVANA3.equals(source.getScraperType());
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .get();

        String title = doc.selectFirst("h1.title.page-title-hero").text();
        String description = doc.selectFirst(".backdrop-info > p").text();
        String thumbnail = doc.selectFirst(".backdrop-info figure img").attr("src");
        
        // Extraer servidor de video desde data-server
        String videoUrl = "";
        Elements serverElements = doc.select("ul.tabs-video li[data-server]");
        if (!serverElements.isEmpty()) {
            // Tomamos el primer servidor encontrado por defecto
            videoUrl = serverElements.first().attr("data-server");
        }

        return Movie.builder()
                .title(title)
                .description(description)
                .thumbnail(thumbnail)
                .videoUrl(videoUrl)
                .url(url)
                .build();
    }

    @Override
    public List<HomeContentDTO> scrapeList(Source source) throws Exception {
        List<HomeContentDTO> summaries = new ArrayList<>();
        Document doc = Jsoup.connect(source.getBaseUrl())
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .timeout(30000)
                .get();

        // Selector para los contenedores de películas/series en la home
        Elements elements = doc.select("ul.MovieList.Rows > li.TPostMv");

        for (Element el : elements) {
            String title = el.select(".Title").text();
            String poster = el.select("img").attr("src");
            String rating = el.select(".Vote").text();
            String url = el.select("a").attr("abs:href");
            ContentType type = url.contains("/pelicula/") ? ContentType.MOVIE : ContentType.SERIES;

            summaries.add(HomeContentDTO.builder()
                    .title(title)
                    .posterUrl(poster)
                    .rating(rating)
                    .contentUrl(url)
                    .type(type)
                    .build());
        }
        return summaries;
    }
}
