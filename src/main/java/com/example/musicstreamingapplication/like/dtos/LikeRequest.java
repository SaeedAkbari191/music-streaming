package com.example.musicstreamingapplication.like.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LikeRequest {
    private Long userId;
    private Long trackId;
}
