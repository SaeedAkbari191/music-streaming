package com.example.musicstreamingapplication.security.repositories;


import com.example.musicstreamingapplication.security.model.RefreshToken;
import com.example.musicstreamingapplication.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {


    void deleteByUser(User user);

    Optional<RefreshToken> findByTokenHash(String hash);

    List<RefreshToken> findByUser(User user);

    Optional<RefreshToken> findByUserAndDeviceId(User user, String deviceId);

}

