// FavoriteService.java
package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.reviewer.ReviewerResponse;
import com.example.demo.entity.FavoriteReviewer;
import com.example.demo.entity.User;
import com.example.demo.repository.FavoriteReviewerRepository;
import com.example.demo.repository.UserRepository;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteReviewerRepository repo;

    @Autowired
    private UserRepository userRepository;

    // ✅ Add favorite
    public String addFavorite(String email, Long reviewerId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User reviewer = userRepository.findById(reviewerId)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        if (repo.existsByUserAndReviewer(user, reviewer)) {
            return "Already added";
        }

        FavoriteReviewer fav = new FavoriteReviewer();
        fav.setUser(user);
        fav.setReviewer(reviewer);

        repo.save(fav);

        return "Reviewer added to favorites";
    }

    // ✅ Remove favorite
    public String removeFavorite(String email, Long reviewerId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User reviewer = userRepository.findById(reviewerId)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));

        FavoriteReviewer fav = repo.findByUserAndReviewer(user, reviewer)
                .orElseThrow(() -> new RuntimeException("Favorite not found"));

        repo.delete(fav);

        return "Reviewer removed from favorites";
    }

    // ✅ Get favorites
    public List<ReviewerResponse> getFavorites(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return repo.findByUser(user)
                .stream()
                .map(f -> new ReviewerResponse(
                        f.getReviewer().getId(),
                        f.getReviewer().getUsername(),
                        f.getReviewer().getEmail(),
                        f.getReviewer().getProfilePhoto(),
                        f.getReviewer().getAbout()
                ))
                .toList();
    }
}