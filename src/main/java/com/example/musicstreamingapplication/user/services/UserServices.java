package com.example.musicstreamingapplication.user.services;

import com.example.musicstreamingapplication.user.dtos.UserRequest;
import com.example.musicstreamingapplication.user.dtos.UserResponse;

public interface UserServices {

    UserResponse register(UserRequest userRequest);

    void delete(Long id);
}
