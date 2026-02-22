package com.example.musicstreamingapplication.playlist.services;

import com.example.musicstreamingapplication.playlist.dtos.AddTrackRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistResponse;
import com.example.musicstreamingapplication.track.dtos.TrackResponse;

import java.util.List;

public interface PlaylistService {

    PlaylistResponse create(PlaylistRequest request);

    void addTrack(Long playlistId, AddTrackRequest request);

    List<TrackResponse> getTracks(Long playlistId);
}
