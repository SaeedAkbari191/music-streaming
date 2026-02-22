package com.example.musicstreamingapplication.security.auth;

import com.example.musicstreamingapplication.security.model.RefreshToken;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TokenPair {

    private String rawToken;
    private RefreshToken entity;
}

