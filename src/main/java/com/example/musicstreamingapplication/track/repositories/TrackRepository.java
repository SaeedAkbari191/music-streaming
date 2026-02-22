package com.example.musicstreamingapplication.track.repositories;

import com.example.musicstreamingapplication.track.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TrackRepository extends JpaRepository<Track, Long> {

    List<Track> findByAlbumIdOrderByTrackNumber(Long albumId);

    @Query("SELECT COALESCE(MAX(t.trackNumber), 0) FROM Track t WHERE t.album.id = :albumId")
    Integer findMaxTrackNumberByAlbumId(Long albumId);

}
