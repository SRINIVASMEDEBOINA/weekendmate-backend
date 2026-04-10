package com.example.demo.dto.review;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {

	private Long id; 
	private Long movieId;
    private String username;
    private int rating;
    private String comment;
}
