package com.example.musicstreamingapplication.security.service;

import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class TokenHashService {

    public String hash(String token) {
        return BCrypt.hashpw(token, BCrypt.gensalt());
    }

    public boolean matches(String raw, String hash) {
        return BCrypt.checkpw(raw, hash);
    }
}

