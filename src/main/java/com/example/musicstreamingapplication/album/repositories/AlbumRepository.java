package com.example.musicstreamingapplication.album.repositories;

import com.example.musicstreamingapplication.album.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByArtistId(Long artistId);
}
