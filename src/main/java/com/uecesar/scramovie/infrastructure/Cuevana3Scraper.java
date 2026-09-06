package com.uecesar.scramovie.infrastructure;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.uecesar.scramovie.domain.Content;
import com.uecesar.scramovie.domain.Movie;
import com.uecesar.scramovie.domain.Source;
import com.uecesar.scramovie.domain.type.ContentType;
import com.uecesar.scramovie.domain.type.ScraperType;
import com.uecesar.scramovie.dto.content.HomeContentDTO;
import lombok.RequiredArgsConstructor;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Cuevana3Scraper implements MovieScraper {

    private final BrowserService browserService;

    @Override
    public boolean supports(Source source) {
        return ScraperType.CUEVANA3.equals(source.getScraperType()) || source.getScraperType() == null;
    }

    @Override
    public Content scrapeContent(String url, Source source) throws Exception {
        Document doc = browserService.getRenderedDocument(url);

        String title = extractText(doc, source.getTitleSelector());
        String description = extractText(doc, source.getDescriptionSelector());
        String thumbnail = extractAttr(doc, source.getThumbnailSelector(), "src");
        
        String videoUrl = extractAttr(doc, source.getVideoUrlSelector(), "src");

        return Movie.builder()
                .title(title)
                .description(description)
                .thumbnail(thumbnail)
                .videoUrl(videoUrl)
                .url(url)
                .build();
    }

    private String extractText(Document doc, String selector) {
        if (selector == null || selector.isEmpty()) return null;
        org.jsoup.nodes.Element el = doc.select(selector).first();
        return el != null ? el.text() : null;
    }

    private String extractAttr(Document doc, String selector, String attr) {
        if (selector == null || selector.isEmpty()) return null;
        org.jsoup.nodes.Element el = doc.select(selector).first();
        return el != null ? el.attr(attr) : null;
    }

    @Override
    public List<HomeContentDTO> scrapeList(Source source) throws Exception {
        System.out.println("DEBUG: Iniciando scrapeList para: " + source.getName());
        Document doc = browserService.getRenderedDocument(source.getBaseUrl());
        
        List<HomeContentDTO> summaries = new ArrayList<>();
        Elements elements = doc.select(".TPost.C");
        System.out.println("DEBUG: Elementos encontrados: " + elements.size());

        for (Element el : elements) {
            System.out.println("DEBUG: Procesando elemento: " + el.html().substring(0, Math.min(el.html().length(), 100)));
            String title = el.select(".Title").first() != null ? el.select(".Title").first().text() : "N/A";
            String poster = el.select(".Image img").attr("src");
            String url = el.select("a").attr("abs:href");
            
            System.out.println("DEBUG: Extraído - Título: " + title + ", URL: " + url);

            ContentType type = url.contains("/serie/") ? ContentType.SERIES : ContentType.MOVIE;

            summaries.add(HomeContentDTO.builder()
                    .title(title)
                    .posterUrl(poster)
                    .rating(el.select(".Vote").text())
                    .contentUrl(url)
                    .type(type)
                    .build());
        }
        return summaries;
    }
}
