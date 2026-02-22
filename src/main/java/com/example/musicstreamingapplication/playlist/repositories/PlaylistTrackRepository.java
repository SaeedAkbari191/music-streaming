package com.example.musicstreamingapplication.playlist.repositories;

import com.example.musicstreamingapplication.playlist.model.PlaylistTrack;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistTrackRepository extends JpaRepository<PlaylistTrack, Long> {

    List<PlaylistTrack> findByPlaylistIdOrderByPosition(Long playlistId);

    int countByPlaylistId(Long playlistId);
}

