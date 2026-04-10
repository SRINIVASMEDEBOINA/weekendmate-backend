package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "suggested_movie",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"reviewer_id", "movie_id", "type"}
    )
)
public class SuggestedMovie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long movieId;

    @Enumerated(EnumType.STRING)
    private SuggestionType type; // ✅ WEEK / ALL_TIME

    @ManyToOne
    @JoinColumn(name = "reviewer_id")
    private User reviewer;
}