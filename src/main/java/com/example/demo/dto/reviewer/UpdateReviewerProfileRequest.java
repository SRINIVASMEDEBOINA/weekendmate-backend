package com.example.demo.dto.reviewer;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateReviewerProfileRequest {

    private String username;
    private String about;
    private String profilePhoto;

}