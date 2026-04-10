package com.example.demo.service;

import com.example.demo.dto.auth.*;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ REGISTER
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new RuntimeException("Username is required");
        }

        System.out.println("REGISTER STARTED");

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setAbout(request.getAbout());

        // ✅ SAVE USER
        User savedUser = userRepository.save(user);

        System.out.println("USER SAVED: " + savedUser.getEmail());

        // ✅ HTML EMAIL TEMPLATE
        String html = """
        <!DOCTYPE html>
        <html>
        <body style="font-family: Arial; background-color:#f4f4f4; padding:20px;">

            <div style="max-width:600px; margin:auto; background:white; padding:20px; border-radius:10px;">

                <h2 style="color:#ff4b2b;">🎬 Welcome to WeekendMate</h2>

                <p>Hi <b>%s</b>,</p>

                <p>Your registration was successful 🎉</p>

                <p>Start exploring movies and reviewers now 🍿</p>

                <div style="text-align:center; margin:30px;">
                    <a href="http://localhost:3000"
                       style="background:#ff4b2b; color:white; padding:12px 20px;
                       text-decoration:none; border-radius:5px;">
                       Explore Now
                    </a>
                </div>

            </div>

        </body>
        </html>
        """.formatted(savedUser.getUsername());

        System.out.println("CALLING EMAIL SERVICE");

        // ✅ SEND EMAIL (SAFE WAY)
        try {
            emailService.sendHtmlEmail(
                savedUser.getEmail(),
                "Welcome to WeekendMate 🎉",
                html
            );
            System.out.println("EMAIL SENT SUCCESS ✅");
        } catch (Exception e) {
            System.out.println("EMAIL FAILED ❌");
            e.printStackTrace();
        }

        return "User registered successfully";
    }

    // ✅ LOGIN
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        return new AuthResponse(
                token,
                user.getRole().name(),
                user.getId(),
                user.getUsername()
        );
    }
}