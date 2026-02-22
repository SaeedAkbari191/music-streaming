package com.example.musicstreamingapplication.track.controller;

import com.example.musicstreamingapplication.streaming.service.StreamingService;
import com.example.musicstreamingapplication.track.dtos.TrackResponse;
import com.example.musicstreamingapplication.track.services.TrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/tracks")
@RequiredArgsConstructor
public class TrackController {

    private final TrackService trackService;
    private final StreamingService streamingService;

    // CREATE
    @PostMapping(consumes = "multipart/form-data")
    public TrackResponse create(
            @RequestParam String title,
            @RequestParam Integer duration,
            @RequestParam Long albumId,
            @RequestParam MultipartFile audio
    ) {
        return trackService.create(title, duration, albumId, audio);
    }

    // REPLACE AUDIO
    @PutMapping(value = "/{id}/audio", consumes = "multipart/form-data")
    public TrackResponse updateAudio(
            @PathVariable Long id,
            @RequestParam MultipartFile audio
    ) {
        return trackService.replaceAudio(id, audio);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        trackService.delete(id);
    }



    @GetMapping("/{id}/stream")
    public ResponseEntity<?> stream(
            @PathVariable Long id,
            @RequestHeader(value = "Range", required = false) String range
    ) {
        return streamingService.streamTrack(id, range);
    }


    @GetMapping("/album/{albumId}")
    public List<TrackResponse> getByAlbum(@PathVariable Long albumId) {
        return trackService.getByAlbum(albumId);
    }
}
