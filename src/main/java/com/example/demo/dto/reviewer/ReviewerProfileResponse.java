package com.example.demo.dto.reviewer;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewerProfileResponse {

    private String reviewerName;
    private List<Long> suggestedMovies;
    private String about;// movieIds
}
