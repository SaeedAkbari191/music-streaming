package com.example.musicstreamingapplication.streaming.dto;

import lombok.Builder;
import lombok.Getter;

import java.io.InputStream;

@Getter
@Builder
public class StreamingData {

    private InputStream stream;
    private long fileSize;
    private long start;
    private long end;
    private long contentLength;
    private boolean partial;
}
