package com.example.musicstreamingapplication.security.blacklist;

import com.example.musicstreamingapplication.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutService {

    private final JwtService jwtService;
    private final TokenBlacklistService blacklistService;

    public void logout(String accessToken) {

        long remaining =
                jwtService.getRemainingValidity(accessToken);

        blacklistService.blacklistToken(accessToken, remaining);
    }
}
