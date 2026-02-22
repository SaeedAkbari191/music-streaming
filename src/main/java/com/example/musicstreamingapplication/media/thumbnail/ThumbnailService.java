package com.example.musicstreamingapplication.media.thumbnail;

import org.springframework.stereotype.Service;

@Service
public class ThumbnailService {

    public String generate(String objectName) {

        // TODO waveform generation later

        return "thumbnails/" + objectName + ".jpg";
    }
}