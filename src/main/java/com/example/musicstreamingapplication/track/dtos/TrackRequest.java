package com.example.musicstreamingapplication.track.dtos;

import lombok.Data;

@Data
public class TrackRequest {
    private String title;
    private Integer duration;
//    private String audioUrl;
//    private Integer trackNumber;
    private Long albumId;
}
