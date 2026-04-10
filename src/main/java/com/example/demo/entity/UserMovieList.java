package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserMovieList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long movieId;

    @Enumerated(EnumType.STRING)
    private ListType type;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}