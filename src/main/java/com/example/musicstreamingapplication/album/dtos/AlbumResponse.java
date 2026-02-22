package com.example.musicstreamingapplication.album.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AlbumResponse {
    private Long id;
    private String title;
    private Integer releaseYear;
    private String coverImageUrl;
    private Long artistId;
    private String artistName;
}
