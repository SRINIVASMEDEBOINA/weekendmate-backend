package com.example.demo.dto.reviewer;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReviewerResponse {

    private Long id;
    private String username;
    private String email;
    private String profilePhoto;
    private String about;
}