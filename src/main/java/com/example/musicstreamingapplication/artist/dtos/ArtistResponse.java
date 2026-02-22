package com.example.musicstreamingapplication.artist.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ArtistResponse {
    private Long id;
    private String name;
    private String bio;
    private String imageUrl;
}
