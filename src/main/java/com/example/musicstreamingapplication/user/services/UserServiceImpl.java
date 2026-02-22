package com.example.musicstreamingapplication.user.services;

import com.example.musicstreamingapplication.user.dtos.RoleDto;
import com.example.musicstreamingapplication.user.dtos.UserRequest;
import com.example.musicstreamingapplication.user.dtos.UserResponse;
import com.example.musicstreamingapplication.user.model.Role;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.RoleRepository;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServices {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse register(UserRequest userRequest) {

        List<Role> roles = userRequest.getRoleDtos()
                .stream()
                .map(roleDto -> roleRepository.findByName(roleDto.getName())
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleDto.getName())))
                .collect(Collectors.toList());

        User user = User.builder()
                .username(userRequest.getUsername())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .email(userRequest.getEmail())
                .roles(roles)
                .build();

        User saveUser = userRepository.save(user);

        return changeToUserResponse(saveUser);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }


    private Role changeToRole(RoleDto roleDto) {
        return Role.builder()
                .name(roleDto.getName())
                .build();
    }

    private UserResponse changeToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roleDtos(
                        user.getRoles().stream()
                                .map(item -> RoleDto.builder()
                                        .name(item.getName())
                                        .build())
                                .collect(Collectors.toList())
                )

                .build();
    }
}
