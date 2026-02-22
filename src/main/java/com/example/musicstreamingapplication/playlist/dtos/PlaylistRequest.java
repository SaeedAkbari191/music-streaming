package com.example.musicstreamingapplication.playlist.dtos;

import lombok.Data;

@Data
public class PlaylistRequest {
    private String name;
    private Long userId;
}
