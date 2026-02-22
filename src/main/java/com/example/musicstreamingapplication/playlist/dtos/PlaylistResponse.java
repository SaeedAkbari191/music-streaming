package com.example.musicstreamingapplication.playlist.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PlaylistResponse {
    private Long id;
    private String name;
}

