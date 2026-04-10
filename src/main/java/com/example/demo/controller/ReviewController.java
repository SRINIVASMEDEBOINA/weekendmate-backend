package com.example.demo.controller;

import com.example.demo.dto.review.*;
import com.example.demo.service.ReviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/review")
public class ReviewController {

    @Autowired
    private ReviewService service;

    // ✅ Add Review
    @PostMapping("/add")
    public String addReview(@RequestBody ReviewRequest request, Principal principal) {
        return service.addReview(principal.getName(), request);
    }

    // ✅ Get Reviews
    @GetMapping("/{movieId}")
    public List<ReviewResponse> getReviews(@PathVariable Long movieId) {
        return service.getReviews(movieId);
    }

    // ✅ Delete Review
    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.deleteReview(id);
        return "Deleted successfully";
    }
    
    @GetMapping("/all")
    public List<ReviewResponse> getAllReviews() {
        return service.getAllReviews();
    }
    
    @GetMapping("/my")
    public List<ReviewResponse> myReviews(Principal principal) {
        return service.getReviewsByUser(principal.getName());
    }
}
