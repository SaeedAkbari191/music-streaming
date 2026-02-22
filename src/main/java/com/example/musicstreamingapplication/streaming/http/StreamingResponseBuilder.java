package com.example.musicstreamingapplication.streaming.http;

import com.example.musicstreamingapplication.streaming.dto.StreamingData;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class StreamingResponseBuilder {

    public static ResponseEntity<InputStreamResource> build(
            StreamingData data
    ) {

        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept-Ranges", "bytes");
        headers.add("Content-Type", "audio/mpeg");

        if (data.isPartial()) {

            headers.add(
                    "Content-Range",
                    "bytes " + data.getStart()
                            + "-" + data.getEnd()
                            + "/" + data.getFileSize()
            );

            headers.setContentLength(data.getContentLength());

            return ResponseEntity
                    .status(HttpStatus.PARTIAL_CONTENT)
                    .headers(headers)
                    .body(new InputStreamResource(data.getStream()));
        }

        headers.setContentLength(data.getFileSize());

        return ResponseEntity.ok()
                .headers(headers)
                .body(new InputStreamResource(data.getStream()));
    }
}

