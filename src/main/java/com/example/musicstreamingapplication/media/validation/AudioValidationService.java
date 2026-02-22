package com.example.musicstreamingapplication.media.validation;

import com.example.musicstreamingapplication.media.metadata.AudioMetadata;
import org.springframework.stereotype.Service;

@Service
public class AudioValidationService {

    public void validate(AudioMetadata metadata) {

        if (metadata.getBitrate() < 64000)
            throw new RuntimeException("Bitrate too low");

        if (metadata.getSampleRate() < 22050)
            throw new RuntimeException("Sample rate too low");
    }
}
