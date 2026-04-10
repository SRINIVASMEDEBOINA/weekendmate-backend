package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.FavoriteReviewer;
import com.example.demo.entity.User;

public interface FavoriteReviewerRepository extends JpaRepository<FavoriteReviewer, Long> {

    // ✅ Get all favorites of a user
    List<FavoriteReviewer> findByUser(User user);

    // ✅ Check if reviewer already favorited
    boolean existsByUserAndReviewer(User user, User reviewer);

    // ✅ Find specific favorite record for unfavorite
    Optional<FavoriteReviewer> findByUserAndReviewer(User user, User reviewer);
}