package com.example.musicstreamingapplication.security.blacklist;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {

    private final StringRedisTemplate redisTemplate;

    private static final String PREFIX = "blacklist:";

    // اضافه کردن token به blacklist
    public void blacklistToken(String token, long remainingMillis) {

        redisTemplate.opsForValue().set(
                PREFIX + token,
                "revoked",
                Duration.ofMillis(remainingMillis)
        );
    }

    // بررسی blacklist
    public boolean isBlacklisted(String token) {
        return Boolean.TRUE.equals(
                redisTemplate.hasKey(PREFIX + token)
        );
    }
}
