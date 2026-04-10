package com.example.demo.controller;

import com.example.demo.dto.movie.AddMovieRequest;
import com.example.demo.entity.User;
import com.example.demo.entity.UserMovieList;
import com.example.demo.service.MovieListService;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private MovieListService service;

    @Autowired
    private UserService userService;

    // ================= MOVIE APIs =================

    @PostMapping("/movie/add")
    public String addMovie(@RequestBody AddMovieRequest request, Principal principal) {
        return service.addMovie(principal.getName(), request);
    }

    @DeleteMapping("/movie/remove/{movieId}")
    public String removeMovie(@PathVariable("movieId") Long movieId, Principal principal) {
        return service.removeMovie(principal.getName(), movieId);
    }

    @GetMapping("/favorites")
    public List<UserMovieList> getFavorites(Principal principal) {
        return service.getFavorites(principal.getName());
    }

    @GetMapping("/wishlist")
    public List<UserMovieList> getWishlist(Principal principal) {
        return service.getWishlist(principal.getName());
    }

    // ================= USER PROFILE APIs =================

    // ✅ GET PROFILE
    @GetMapping("/profile")
    public User getProfile(Principal principal) {
        return userService.getProfile(principal.getName());
    }

    // ✅ UPDATE PROFILE
    @PutMapping("/profile")
    public User updateProfile(@RequestBody User user, Principal principal) {
        return userService.updateProfile(principal.getName(), user);
    }
}