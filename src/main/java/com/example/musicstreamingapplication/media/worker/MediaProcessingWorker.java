package com.example.musicstreamingapplication.media.worker;

import com.example.musicstreamingapplication.media.processor.MediaProcessingService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MediaProcessingWorker {

    private final MediaProcessingService mediaProcessingService;

    @Async
    public void process(Long trackId, String objectName) {
        mediaProcessingService.processTrack(trackId, objectName);
    }
}
