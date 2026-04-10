package com.example.demo.controller;

import com.example.demo.service.MoodRecommendationService;
import com.example.demo.service.TmdbService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private TmdbService service;
    
    @Autowired
    private MoodRecommendationService moodRecommendationService;

    @GetMapping("/popular")
    public String popular() {
        return service.getPopularMovies();
    }

    @GetMapping("/top-rated")
    public String topRated() {
        return service.getTopRatedMovies();
    }

    @GetMapping("/trending")
    public String trending() {
        return service.getTrendingMovies();
    }

    @GetMapping("/language/{lang}")
    public String byLanguage(@PathVariable("lang") String lang) {
        return service.getMoviesByLanguage(lang);
    }

    @GetMapping("/search")
    public String search(@RequestParam("q") String q) {
        return service.searchMovies(q);
    }

    // ✅ NEW COMBINED API (IMPORTANT)
    @GetMapping("/full/{id}")
    public String fullMovie(@PathVariable("id") Long id) {
        return service.getFullMovieData(id);
    }
    
    @PostMapping("/recommend")
    public String recommendMovies(@RequestBody Map<String, String> request) {
        String mood = request.get("mood");
        return moodRecommendationService.recommendMovies(mood);
    }
}