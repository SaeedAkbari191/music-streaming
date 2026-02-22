package com.example.musicstreamingapplication.playlist.controller;

import com.example.musicstreamingapplication.playlist.dtos.AddTrackRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistResponse;
import com.example.musicstreamingapplication.playlist.services.PlaylistService;
import com.example.musicstreamingapplication.track.dtos.TrackResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistService playlistService;

    @PostMapping
    public PlaylistResponse create(@RequestBody PlaylistRequest request) {
        return playlistService.create(request);
    }

    @PostMapping("/{playlistId}/tracks")
    public void addTrack(
            @PathVariable Long playlistId,
            @RequestBody AddTrackRequest request) {
        playlistService.addTrack(playlistId, request);
    }

    @GetMapping("/{playlistId}/tracks")
    public List<TrackResponse> getTracks(@PathVariable Long playlistId) {
        return playlistService.getTracks(playlistId);
    }
}
