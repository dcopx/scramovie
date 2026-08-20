package com.uecesar.scramovie.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

@Service
public class LinkCrawlerService {

    public Set<String> getInternalMovieLinks(String baseUrl) throws IOException {
        Set<String> movieLinks = new HashSet<>();

        Document doc = Jsoup.connect(baseUrl)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .timeout(10000)
                .get();

        // Extraer todos los enlaces <a>
        Elements links = doc.select("a[href]");

        for (Element link : links) {
            String absUrl = link.attr("abs:href"); // Convierte rutas relativas a absolutas

            // Filtrar solo rutas internas que apunten a contenido (ej. /pelicula/ o /serie/)
            if (absUrl.startsWith(baseUrl) && (absUrl.contains("/pelicula/") || absUrl.contains("/serie/"))) {
                movieLinks.add(absUrl);
            }
        }

        return movieLinks;
    }

    public Set<String> getInternalSectionLinks(String baseUrl) throws IOException {
        Set<String> sectionLinks = new HashSet<>();

        Document doc = Jsoup.connect(baseUrl)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                .timeout(10000)
                .get();

        Elements links = doc.select("a[href]");

        for (Element link : links) {
            String absUrl = link.attr("abs:href");

            // Filter for internal links that are not specific movie/series pages
            if (absUrl.startsWith(baseUrl) &&
                !absUrl.contains("/pelicula/") &&
                !absUrl.contains("/serie/") &&
                !absUrl.equals(baseUrl + "/") && // Exclude the base URL itself if it's just the root
                !absUrl.equals(baseUrl) &&
                !absUrl.contains("#") // Exclude anchor links on the same page
            ) {
                sectionLinks.add(absUrl);
            }
        }
        return sectionLinks;
    }
}
