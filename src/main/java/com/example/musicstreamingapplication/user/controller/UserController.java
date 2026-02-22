package com.example.musicstreamingapplication.user.controller;

import com.example.musicstreamingapplication.security.blacklist.LogoutService;
import com.example.musicstreamingapplication.security.service.DeviceDetectorService;
import com.example.musicstreamingapplication.security.service.RefreshTokenService;
import com.example.musicstreamingapplication.user.services.UserServices;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserServices userServices;

    private final RefreshTokenService refreshTokenService;
    private final DeviceDetectorService deviceDetector;
    private final LogoutService logoutService;   // 🔥 اضافه


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userServices.delete(id);
    }

    // 🔥 logout production grade
    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            HttpServletRequest request,
            Authentication authentication
    ) {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            logoutService.logout(token);  // blacklist access token
        }

        refreshTokenService.deleteByUsername(authentication.getName());

        return ResponseEntity.ok("Logged out");
    }
}
