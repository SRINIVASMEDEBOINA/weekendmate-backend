package com.example.demo.service;


import org.springframework.stereotype.Service;

@Service
public class OpenAIService {

    public String analyzeMood(String mood) {

        mood = mood.toLowerCase();

        if (mood.contains("sad")) {
            return "35,10751"; // Comedy, Family
        }

        if (mood.contains("happy")) {
            return "35,16"; // Comedy, Animation
        }

        if (mood.contains("excited")) {
            return "28,53"; // Action, Thriller
        }

        if (mood.contains("romantic")) {
            return "10749,18"; // Romance, Drama
        }
        
        if (mood.contains("angry")) {
            return "28,80"; // Action, Crime
        }

        if (mood.contains("bored")) {
            return "12,35"; // Adventure, Comedy
        }

        if (mood.contains("stressed")) {
            return "10751,16"; // Family, Animation
        }

        if (mood.contains("scared")) {
            return "27,53"; // Horror, Thriller
        }

        if (mood.contains("nostalgic")) {
            return "18,36"; // Drama, History
        }

        return "18"; // Default Drama
    }
}