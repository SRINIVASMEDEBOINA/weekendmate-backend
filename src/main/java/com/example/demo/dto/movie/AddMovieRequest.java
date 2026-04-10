package com.example.demo.dto.movie;

import com.example.demo.entity.ListType;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddMovieRequest {

    private Long movieId;
    private ListType type; // FAVORITE / WISHLIST
}
