package com.example.musicstreamingapplication.playlist.services;

import com.example.musicstreamingapplication.playlist.dtos.AddTrackRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistRequest;
import com.example.musicstreamingapplication.playlist.dtos.PlaylistResponse;
import com.example.musicstreamingapplication.playlist.model.Playlist;
import com.example.musicstreamingapplication.playlist.model.PlaylistTrack;
import com.example.musicstreamingapplication.playlist.repositories.PlaylistRepository;
import com.example.musicstreamingapplication.playlist.repositories.PlaylistTrackRepository;
import com.example.musicstreamingapplication.track.dtos.TrackResponse;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayListServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistTrackRepository playlistTrackRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;

    @Override
    public PlaylistResponse create(PlaylistRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Playlist playlist = Playlist.builder()
                .name(request.getName())
                .user(user)
                .build();

        playlistRepository.save(playlist);

        return PlaylistResponse.builder()
                .id(playlist.getId())
                .name(playlist.getName())
                .build();
    }

    @Override
    public void addTrack(Long playlistId, AddTrackRequest request) {

        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist not found"));

        Track track = trackRepository.findById(request.getTrackId())
                .orElseThrow(() -> new RuntimeException("Track not found"));

        int position = playlistTrackRepository.countByPlaylistId(playlistId) + 1;

        PlaylistTrack playlistTrack = PlaylistTrack.builder()
                .playlist(playlist)
                .track(track)
                .position(position)
                .build();

        playlistTrackRepository.save(playlistTrack);
    }

    @Override
    public List<TrackResponse> getTracks(Long playlistId) {

        return playlistTrackRepository.findByPlaylistIdOrderByPosition(playlistId)
                .stream()
                .map(pt -> TrackResponse.builder()
                        .id(pt.getTrack().getId())
                        .title(pt.getTrack().getTitle())
                        .duration(pt.getTrack().getDuration())
                        .audioUrl(pt.getTrack().getAudioObjectName())
                        .trackNumber(pt.getPosition())
                        .albumId(pt.getTrack().getAlbum().getId())
                        .albumTitle(pt.getTrack().getAlbum().getTitle())
                        .build())
                .toList();
    }
}

