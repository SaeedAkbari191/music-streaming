package com.example.musicstreamingapplication.streaming.service;

import com.example.musicstreamingapplication.storage.service.StorageService;
import com.example.musicstreamingapplication.streaming.dto.StreamingData;
import com.example.musicstreamingapplication.streaming.http.StreamingResponseBuilder;
import com.example.musicstreamingapplication.streaming.util.HttpRangeParser;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class StreamingService {

    private final TrackRepository trackRepository;
    private final StorageService storageService;

    public ResponseEntity<?> streamTrack(
            Long trackId,
            String range
    ) {

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));

        if (track.getAudioObjectName() == null)
            throw new RuntimeException("No audio");

        String objectName = track.getAudioObjectName();

        long fileSize =
                storageService.getFileSize(objectName);

        long[] parsed =
                HttpRangeParser.parse(range, fileSize);

        long start = parsed[0];
        long end = parsed[1];

        long length = end - start + 1;

        InputStream stream =
                storageService.getObject(objectName, start, length);

        StreamingData data =
                StreamingData.builder()
                        .stream(stream)
                        .fileSize(fileSize)
                        .start(start)
                        .end(end)
                        .contentLength(length)
                        .partial(range != null)
                        .build();

        return StreamingResponseBuilder.build(data);
    }
}

