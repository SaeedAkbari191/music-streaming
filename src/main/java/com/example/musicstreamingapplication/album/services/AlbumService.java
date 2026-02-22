package com.example.musicstreamingapplication.album.services;

import com.example.musicstreamingapplication.album.dtos.AlbumResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AlbumService {

    AlbumResponse create(
            String title,
            Integer releaseYear,
            Long artistId,
            MultipartFile cover
    );


    List<AlbumResponse> getAll();

    List<AlbumResponse> getByArtist(Long artistId);

    AlbumResponse updateCover(Long albumId, MultipartFile cover);

    void delete(Long albumId);
}
