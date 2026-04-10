package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.*;

import java.util.List;
import java.util.Optional;

public interface SuggestedMovieRepository extends JpaRepository<SuggestedMovie, Long> {

    // 🔹 OLD METHODS (keep if used anywhere)
    List<SuggestedMovie> findByReviewer(User reviewer);

    Optional<SuggestedMovie> findByReviewerAndMovieId(User reviewer, Long movieId);

    // 🔹 NEW METHODS (for WEEK / ALL_TIME)
    List<SuggestedMovie> findByReviewerAndType(User reviewer, SuggestionType type);

    Optional<SuggestedMovie> findByReviewerAndMovieIdAndType(
            User reviewer, Long movieId, SuggestionType type
    );
}