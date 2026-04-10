package com.example.demo.dto.auth;

import com.example.demo.entity.Role;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String username;
    private String email;
    private String password;
    private Role role;
    private String about; 
}