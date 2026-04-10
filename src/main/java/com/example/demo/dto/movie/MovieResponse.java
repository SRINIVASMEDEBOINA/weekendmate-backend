package com.example.demo.dto.movie;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieResponse {

    private Long movieId;
    private String title;
    private String poster;
}
