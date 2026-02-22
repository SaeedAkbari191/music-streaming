package com.example.musicstreamingapplication.album.dtos;

import lombok.Data;

@Data
public class AlbumRequest {
    private String title;
    private Integer releaseYear;
    //    private String coverImageUrl;
    private Long artistId;
}
