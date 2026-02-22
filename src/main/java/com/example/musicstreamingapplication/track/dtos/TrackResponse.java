package com.example.musicstreamingapplication.track.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrackResponse {
    private Long id;
    private String title;
    private Integer duration;
    private String audioUrl;
    private Integer trackNumber;

    private Long albumId;
    private String albumTitle;

    private String processingStatus;
    private String thumbnailUrl;
}
