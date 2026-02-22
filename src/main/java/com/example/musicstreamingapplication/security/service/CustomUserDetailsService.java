package com.example.musicstreamingapplication.security.service;

import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsernameWithRoles(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // اینجا CustomUserDetails را برمی‌گردانیم
        return new CustomUserDetails(user);
    }
}
