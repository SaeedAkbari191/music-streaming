package com.example.musicstreamingapplication.security.auth;

import com.example.musicstreamingapplication.security.jwt.JwtService;
import com.example.musicstreamingapplication.security.model.RefreshToken;
import com.example.musicstreamingapplication.security.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    // =============================
    // LOGIN
    // =============================
    @Transactional
    public LoginResponse login(
            LoginRequest request,
            String deviceId,
            String deviceName
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String access = jwtService.generateToken(request.getUsername());

        TokenPair pair = refreshTokenService.createRefreshToken(
                request.getUsername(),
                deviceId,
                deviceName
        );

        return LoginResponse.builder()
                .token(access)
                .refreshToken(pair.getRawToken())
                .build();
    }

    // =============================
    // REFRESH TOKEN
    // =============================
    @Transactional
    public LoginResponse refresh(String rawToken) {

        RefreshToken oldToken =
                refreshTokenService.findValidToken(rawToken);

        refreshTokenService.verifyExpiration(oldToken);

        TokenPair pair = refreshTokenService.rotate(oldToken);

        String access =
                jwtService.generateToken(oldToken.getUser().getUsername());

        return LoginResponse.builder()
                .token(access)
                .refreshToken(pair.getRawToken())
                .build();
    }

}


