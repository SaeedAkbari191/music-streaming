package com.example.musicstreamingapplication.security.service;

import com.example.musicstreamingapplication.security.auth.TokenPair;
import com.example.musicstreamingapplication.security.model.RefreshToken;
import com.example.musicstreamingapplication.security.repositories.RefreshTokenRepository;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;
    private final UserRepository userRepository;
    private final TokenHashService tokenHashService;

    private static final long REFRESH_DURATION =
            1000L * 60 * 60 * 24 * 7;

    // =========================================
    // CREATE TOKEN PER DEVICE
    // =========================================
    @Transactional
    public TokenPair createRefreshToken(
            String username,
            String deviceId,
            String deviceName
    ) {

        User user = userRepository.findByUsernameWithRoles(username)
                .orElseThrow();

        // raw token
        String rawToken = UUID.randomUUID().toString();

        RefreshToken token = RefreshToken.builder()
                .user(user)
                .deviceId(deviceId)
                .deviceName(deviceName)
                .tokenHash(tokenHashService.hash(rawToken))
                .expiryDate(Instant.now().plusMillis(REFRESH_DURATION))
                .revoked(false)
                .build();

        repository.save(token);

        return new TokenPair(rawToken, token);
    }

    // =========================================
    // FIND BY RAW TOKEN
    // =========================================
    public RefreshToken findValidToken(String rawToken) {

        List<RefreshToken> tokens = repository.findAll();

        return tokens.stream()
                .filter(t -> tokenHashService.matches(rawToken, t.getTokenHash()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    }

    // =========================================
    // VERIFY
    // =========================================
    public RefreshToken verifyExpiration(RefreshToken token) {

        if (token.isRevoked())
            throw new RuntimeException("Token revoked");

        if (token.getExpiryDate().isBefore(Instant.now()))
            throw new RuntimeException("Token expired");

        return token;
    }

    // =========================================
    // ROTATE SAME DEVICE
    // =========================================
    @Transactional
    public TokenPair rotate(RefreshToken oldToken) {

        oldToken.setRevoked(true);
        repository.save(oldToken);

        return createRefreshToken(
                oldToken.getUser().getUsername(),
                oldToken.getDeviceId(),
                oldToken.getDeviceName()
        );
    }

    // =========================================
    // LOGOUT ALL DEVICES
    // =========================================
    @Transactional
    public void deleteByUsername(String username) {

        User user = userRepository.findByUsernameWithRoles(username)
                .orElseThrow();

        repository.deleteByUser(user);
    }
}
