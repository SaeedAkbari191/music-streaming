package com.example.musicstreamingapplication.security.auth;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class LoginResponse {
    private String token;
    private String refreshToken;
}

