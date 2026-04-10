package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.EmailService;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/mail")
    public String testMail() {
        emailService.sendEmail(
            "s.medeboina@ajacs.in",
            "Test Mail",
            "Working perfectly 🚀"
        );
        return "Mail sent!";
    }
}
