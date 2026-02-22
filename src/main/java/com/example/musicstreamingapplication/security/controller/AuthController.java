package com.example.musicstreamingapplication.security.controller;

import com.example.musicstreamingapplication.security.auth.AuthService;
import com.example.musicstreamingapplication.security.auth.LoginRequest;
import com.example.musicstreamingapplication.security.auth.LoginResponse;
import com.example.musicstreamingapplication.security.auth.RefreshTokenRequest;
import com.example.musicstreamingapplication.security.blacklist.LogoutService;
import com.example.musicstreamingapplication.security.jwt.JwtService;
import com.example.musicstreamingapplication.security.service.DeviceDetectorService;
import com.example.musicstreamingapplication.security.service.RefreshTokenService;
import com.example.musicstreamingapplication.user.dtos.UserRequest;
import com.example.musicstreamingapplication.user.dtos.UserResponse;
import com.example.musicstreamingapplication.user.services.UserServices;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserServices userServices;
    private final RefreshTokenService refreshTokenService;
    private final DeviceDetectorService deviceDetector;
    private final LogoutService logoutService;   // 🔥 اضافه

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest
    ) {

        String deviceId = deviceDetector.getDeviceId(httpRequest);
        String deviceName = deviceDetector.getDeviceName(httpRequest);

        return ResponseEntity.ok(
                authService.login(request, deviceId, deviceName)
        );
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> createUser(
            @RequestBody UserRequest userRequest) {
        return ResponseEntity.ok(userServices.register(userRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(
            @RequestBody RefreshTokenRequest request
    ) {
        return ResponseEntity.ok(
                authService.refresh(request.getRefreshToken()));
    }


}

