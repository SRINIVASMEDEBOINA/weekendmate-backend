package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.*;

import java.util.List;
import java.util.Optional;

public interface UserMovieListRepository extends JpaRepository<UserMovieList, Long> {

    List<UserMovieList> findByUserAndType(User user, ListType type);

    Optional<UserMovieList> findByUserAndMovieId(User user, Long movieId);

    void deleteByUserAndMovieId(User user, Long movieId);
}
