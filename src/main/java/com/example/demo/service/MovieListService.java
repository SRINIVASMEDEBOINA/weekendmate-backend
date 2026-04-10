package com.example.demo.service;

import com.example.demo.dto.movie.AddMovieRequest;
import com.example.demo.entity.*;
import com.example.demo.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieListService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMovieListRepository repo;

    // ✅ Add Movie
    public String addMovie(String email, AddMovieRequest request) {

        User user = userRepository.findByEmail(email).orElseThrow();

        UserMovieList item = new UserMovieList();
        item.setMovieId(request.getMovieId());
        item.setType(request.getType());
        item.setUser(user);

        repo.save(item);

        return "Movie added successfully";
    }

    // ✅ Remove Movie
    @Transactional
    public String removeMovie(String email, Long movieId) {

        User user = userRepository.findByEmail(email).orElseThrow();

        repo.deleteByUserAndMovieId(user, movieId);

        return "Movie removed successfully";
    }

    // ✅ Get Favorites
    public List<UserMovieList> getFavorites(String email) {

        User user = userRepository.findByEmail(email).orElseThrow();

        return repo.findByUserAndType(user, ListType.FAVORITE);
    }

    // ✅ Get Wishlist
    public List<UserMovieList> getWishlist(String email) {

        User user = userRepository.findByEmail(email).orElseThrow();

        return repo.findByUserAndType(user, ListType.WISHLIST);
    }
}
