package com.example.demo.service;

import com.example.demo.dto.review.*;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Add Review
    public String addReview(String email, ReviewRequest request) {

        User user = userRepository.findByEmail(email).orElseThrow();

        Review review = new Review();
        review.setMovieId(request.getMovieId());
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setUser(user);

        reviewRepository.save(review);

        return "Review added successfully";
    }

    // ✅ Common Mapping Method (🔥 updated with movieId)
    private ReviewResponse mapToResponse(Review review) {
        return new ReviewResponse(
        		review.getId(),  
                review.getMovieId(),                 
                review.getUser().getUsername(),
                review.getRating(),
                review.getComment()
        );
    }

    // ✅ Get Reviews by Movie
    public List<ReviewResponse> getReviews(Long movieId) {

        return reviewRepository.findByMovieId(movieId)
                .stream()
                .map(this::mapToResponse)           // ✅ reuse method
                .collect(Collectors.toList());
    }

    // ✅ Get All Reviews
    public List<ReviewResponse> getAllReviews() {
        return reviewRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ✅ Get Reviews by User
    public List<ReviewResponse> getReviewsByUser(String email) {
        return reviewRepository.findByUserEmail(email)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ✅ Delete Review
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}