package com.example.musicstreamingapplication.security.auth;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
