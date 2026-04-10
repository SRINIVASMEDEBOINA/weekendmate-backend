package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class TmdbService {

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate;

    // ✅ Timeout config
    public TmdbService() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(5000);
        this.restTemplate = new RestTemplate(factory);
    }

    // ✅ Common fetch with retry
    private String fetch(String endpoint) {
        String separator = endpoint.contains("?") ? "&" : "?";
        String url = baseUrl + endpoint + separator + "api_key=" + apiKey;

        System.out.println("🔥 TMDB URL: " + url);

        for (int i = 0; i < 3; i++) {
            try {
                String response = restTemplate.getForObject(url, String.class);

                if (response == null || response.isEmpty()) {
                    return "{}";
                }

                return response;

            } catch (Exception e) {
                System.out.println("❌ Retry attempt: " + (i + 1));
                e.printStackTrace();

                if (i == 2) {
                    return "{}";
                }
            }
        }
        return "{}";
    }

    // ✅ APIs

    public String getPopularMovies() {
        return fetch("/movie/popular");
    }

    public String getTopRatedMovies() {
        return fetch("/movie/top_rated");
    }

    public String getTrendingMovies() {
        return fetch("/trending/movie/day");
    }

    public String getMoviesByLanguage(String lang) {
        String endpoint = "/discover/movie?with_original_language=" + lang + "&sort_by=popularity.desc";
        return fetch(endpoint);
    }

    public String searchMovies(String query) {
        String encoded = URLEncoder.encode(query, StandardCharsets.UTF_8);
        return fetch("/search/movie?query=" + encoded);
    }

    // ✅ COMBINED API LOGIC
    public String getFullMovieData(Long id) {

        try {
            String details = fetch("/movie/" + id);
            Thread.sleep(150); // small delay

            String trailers = fetch("/movie/" + id + "/videos");
            Thread.sleep(150);

            String providers = fetch("/movie/" + id + "/watch/providers");

            // ✅ Combine all responses
            return "{"
                    + "\"details\":" + details + ","
                    + "\"trailers\":" + trailers + ","
                    + "\"providers\":" + providers
                    + "}";

        } catch (Exception e) {
            e.printStackTrace();
            return "{}";
        }
    }
    
    public String getMoviesByGenres(String genreIds) {
        String endpoint = "/discover/movie?with_genres=" + genreIds + "&sort_by=popularity.desc";
        return fetch(endpoint);
    }
}