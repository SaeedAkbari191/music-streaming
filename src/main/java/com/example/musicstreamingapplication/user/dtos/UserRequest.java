package com.example.musicstreamingapplication.user.dtos;

import lombok.Data;

import java.util.List;

@Data
public class UserRequest {
    private String username;
    private String email;
    private String password;
    private List<RoleDto> roleDtos;

}
