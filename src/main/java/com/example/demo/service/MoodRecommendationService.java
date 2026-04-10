package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MoodRecommendationService {

    @Autowired
    private OpenAIService openAIService;

    @Autowired
    private TmdbService tmdbService;

    public String recommendMovies(String mood) {
        String genreIds = openAIService.analyzeMood(mood);
        return tmdbService.getMoviesByGenres(genreIds);
    }
}
