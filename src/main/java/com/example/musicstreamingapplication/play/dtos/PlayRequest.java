package com.example.musicstreamingapplication.play.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlayRequest {
    private Long userId;
    private Long trackId;
}
