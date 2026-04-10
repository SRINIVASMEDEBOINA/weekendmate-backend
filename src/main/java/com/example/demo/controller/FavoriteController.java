// FavoriteController.java
package com.example.demo.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.reviewer.ReviewerResponse;
import com.example.demo.service.FavoriteService;

@RestController
@RequestMapping("/api/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService service;

    // ✅ Add favorite reviewer
    @PostMapping("/{reviewerId}")
    public String addFavorite(@PathVariable("reviewerId") Long reviewerId, Principal principal) {
        return service.addFavorite(principal.getName(), reviewerId);
    }

    // ✅ Remove favorite reviewer (Unfavorite)
    @DeleteMapping("/{reviewerId}")
    public String removeFavorite(@PathVariable("reviewerId") Long reviewerId, Principal principal) {
        return service.removeFavorite(principal.getName(), reviewerId);
    }

    // ✅ Get my favorite reviewers
    @GetMapping
    public List<ReviewerResponse> getFavorites(Principal principal) {
        return service.getFavorites(principal.getName());
    }
}