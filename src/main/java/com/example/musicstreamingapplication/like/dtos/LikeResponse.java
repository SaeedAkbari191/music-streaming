package com.example.musicstreamingapplication.like.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class LikeResponse {
    private Long id;
    private Long userId;
    private Long trackId;
    private String trackTitle;
    private LocalDateTime likedAt;
}