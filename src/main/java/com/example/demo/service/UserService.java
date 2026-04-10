package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // 🔍 Common method
    public User getUserByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ GET PROFILE
    public User getProfile(String email) {
        return getUserByEmail(email);
    }

    // ✅ UPDATE PROFILE
    public User updateProfile(String email, User updatedUser) {
        User user = getUserByEmail(email);

        // update only allowed fields
        user.setUsername(updatedUser.getUsername());
        user.setProfilePhoto(updatedUser.getProfilePhoto());

        return repo.save(user);
    }
}