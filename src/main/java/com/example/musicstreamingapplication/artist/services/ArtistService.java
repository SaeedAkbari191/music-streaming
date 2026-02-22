package com.example.musicstreamingapplication.artist.services;

import com.example.musicstreamingapplication.artist.dtos.ArtistRequest;
import com.example.musicstreamingapplication.artist.dtos.ArtistResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ArtistService {

    ArtistResponse create(String name, String bio, MultipartFile image);

    List<ArtistResponse> getAll();

    ArtistResponse getById(Long id);

     ArtistResponse updateImage(Long artistId, MultipartFile image);

     void delete(Long artistId);
}
