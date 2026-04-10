package com.example.demo.service;

import com.example.demo.dto.reviewer.*;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewerService {

    @Autowired
    private SuggestedMovieRepository repo;

    @Autowired
    private UserRepository userRepository;

    // ✅ Suggest Movie
    public String suggestWeek(String email, Long movieId) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        boolean exists = repo.findByReviewerAndMovieIdAndType(
                reviewer, movieId, SuggestionType.WEEK
        ).isPresent();

        if (exists) return "Already suggested for this week";

        SuggestedMovie movie = new SuggestedMovie();
        movie.setMovieId(movieId);
        movie.setReviewer(reviewer);
        movie.setType(SuggestionType.WEEK);

        repo.save(movie);

        return "Suggested for this week";
    }

    // ✅ ALL TIME
    public String suggestAllTime(String email, Long movieId) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        boolean exists = repo.findByReviewerAndMovieIdAndType(
                reviewer, movieId, SuggestionType.ALL_TIME
        ).isPresent();

        if (exists) return "Already suggested for all time";

        SuggestedMovie movie = new SuggestedMovie();
        movie.setMovieId(movieId);
        movie.setReviewer(reviewer);
        movie.setType(SuggestionType.ALL_TIME);

        repo.save(movie);

        return "Suggested for all time";
    }
    
 // ✅ WEEK
    public List<Long> getWeeklySuggestions(String email) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        return repo.findByReviewerAndType(reviewer, SuggestionType.WEEK)
                .stream()
                .map(SuggestedMovie::getMovieId)
                .collect(Collectors.toList());
    }

    // ✅ ALL TIME
    public List<Long> getAllTimeSuggestions(String email) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        return repo.findByReviewerAndType(reviewer, SuggestionType.ALL_TIME)
                .stream()
                .map(SuggestedMovie::getMovieId)
                .collect(Collectors.toList());
    }

    // ✅ Reviewer Profile
    public ReviewerProfileResponse getProfile(Long reviewerId) {

        User reviewer = userRepository.findById(reviewerId).orElseThrow();

        List<Long> movies = repo.findByReviewer(reviewer)
                .stream()
                .map(SuggestedMovie::getMovieId)
                .collect(Collectors.toList());

        return new ReviewerProfileResponse(
                reviewer.getUsername(), 
                movies,                   
                reviewer.getAbout()       
        );
    }
    
    public String unsuggestWeek(String email, Long movieId) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        SuggestedMovie movie = repo.findByReviewerAndMovieIdAndType(
                reviewer, movieId, SuggestionType.WEEK
        ).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found in weekly suggestions"));

        repo.delete(movie);

        return "Removed from weekly suggestions";
    }
    
    public String unsuggestAllTime(String email, Long movieId) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        SuggestedMovie movie = repo.findByReviewerAndMovieIdAndType(
                reviewer, movieId, SuggestionType.ALL_TIME
        ).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found in all-time suggestions"));

        repo.delete(movie);

        return "Removed from all-time suggestions";
    }
 
    public String updateProfile(String email, UpdateReviewerProfileRequest request) {

        User reviewer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // ✅ SAFE UPDATE
        if (request.getUsername() != null && !request.getUsername().isBlank()) {
            reviewer.setUsername(request.getUsername());
        }

        if (request.getAbout() != null) {
            reviewer.setAbout(request.getAbout());
        }

        if (request.getProfilePhoto() != null) {
            reviewer.setProfilePhoto(request.getProfilePhoto());
        }

        userRepository.save(reviewer);

        return "Profile updated successfully";
    }

    public List<ReviewerResponse> getAllReviewers() {
        return userRepository.findAll()
                .stream()
                .filter(u -> u.getRole() == Role.REVIEWER)
                .map(user -> new ReviewerResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getProfilePhoto(),
                        user.getAbout()
                ))
                .collect(Collectors.toList());
    }
}