package com.example.musicstreamingapplication.artist.dtos;

import lombok.Data;

@Data
public class FollowRequest {
    private Long userId;
    private Long artistId;
}
