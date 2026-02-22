package com.example.musicstreamingapplication.media.metadata;

import org.springframework.stereotype.Service;

@Service
public class AudioMetadataExtractorImpl implements AudioMetadataExtractor {

    @Override
    public AudioMetadata extract(String objectName) {

        // TODO real extraction with ffmpeg or mp3agic

        return new AudioMetadata(
                320000,
                44100
        );
    }
}
