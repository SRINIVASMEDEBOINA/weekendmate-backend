package com.example.demo.controller;

import com.example.demo.dto.reviewer.*;
import com.example.demo.entity.User;
import com.example.demo.service.ReviewerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviewer")
public class ReviewerController {

    @Autowired
    private ReviewerService service;

    /** List TMDB movie IDs suggested for the current week (same reviewer). */
    @GetMapping("/suggest/week")
    public ResponseEntity<List<Long>> getWeeklySuggestions(
            @RequestParam("reviewerEmail") String reviewerEmail) {
        return ResponseEntity.ok(service.getWeeklySuggestions(reviewerEmail));
    }

    /** List TMDB movie IDs suggested as all-time (same reviewer). */
    @GetMapping("/suggest/all-time")
    public ResponseEntity<List<Long>> getAllTimeSuggestions(
            @RequestParam("reviewerEmail") String reviewerEmail) {
        return ResponseEntity.ok(service.getAllTimeSuggestions(reviewerEmail));
    }

    @PostMapping("/suggest/week/{movieId}")
    public ResponseEntity<Map<String, String>> suggestWeek(@PathVariable("movieId") Long movieId,
                                                           Principal principal) {
        String message = service.suggestWeek(principal.getName(), movieId);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PostMapping("/suggest/all-time/{movieId}")
    public ResponseEntity<Map<String, String>> suggestAllTime(@PathVariable("movieId") Long movieId,
                                                              Principal principal) {
        String message = service.suggestAllTime(principal.getName(), movieId);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @DeleteMapping("/unsuggest/week/{movieId}")
    public ResponseEntity<Map<String, String>> unsuggestWeek(@PathVariable("movieId") Long movieId,
                                                             Principal principal) {
        String message = service.unsuggestWeek(principal.getName(), movieId);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @DeleteMapping("/unsuggest/all-time/{movieId}")
    public ResponseEntity<Map<String, String>> unsuggestAllTime(@PathVariable("movieId") Long movieId,
                                                                Principal principal) {
        String message = service.unsuggestAllTime(principal.getName(), movieId);
        return ResponseEntity.ok(Map.of("message", message));
    }
    
    
    // ✅ All Reviewers (literal path before /{id} so "all" is never parsed as an id)
    @GetMapping("/all")
    public List<ReviewerResponse> getAllReviewers() {
        return service.getAllReviewers();
    }

    // ✅ Reviewer Profile  
    @GetMapping("/{id}")
    public ReviewerProfileResponse profile(@PathVariable("id") Long id) {
        return service.getProfile(id);
    }
    
    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody UpdateReviewerProfileRequest request,
                                            Principal principal) {

        String message = service.updateProfile(principal.getName(), request);

        return ResponseEntity.ok(Map.of("message", message));
    }
}
