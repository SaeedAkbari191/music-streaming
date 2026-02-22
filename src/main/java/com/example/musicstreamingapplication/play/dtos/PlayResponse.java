package com.example.musicstreamingapplication.play.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class PlayResponse {
    private Long id;
    private Long userId;
    private Long trackId;
    private String trackTitle;
    private LocalDateTime playedAt;
}
