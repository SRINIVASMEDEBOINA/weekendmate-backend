package com.example.demo.dto.review;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRequest {

    private Long movieId;
    private int rating;
    private String comment;
}
