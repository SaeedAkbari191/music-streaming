package com.example.musicstreamingapplication.artist.services;

import com.example.musicstreamingapplication.artist.dtos.ArtistRequest;
import com.example.musicstreamingapplication.artist.dtos.ArtistResponse;
import com.example.musicstreamingapplication.artist.model.Artist;
import com.example.musicstreamingapplication.artist.repositories.ArtistRepository;
import com.example.musicstreamingapplication.storage.service.FileStorageService;
import com.example.musicstreamingapplication.storage.service.SecureFileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtistServiceImpl implements ArtistService {

    private final ArtistRepository artistRepository;
    private final FileStorageService fileStorageService;
    private final SecureFileService secureFileService;


    @Override
    @Transactional
    public ArtistResponse create(String name, String bio, MultipartFile image) {

        String imageUrl =
                fileStorageService.upload(image, "artists/images");

        Artist artist = Artist.builder()
                .name(name)
                .bio(bio)
                .imageUrl(imageUrl)
                .followersCount(0L)
                .build();

        return mapToResponse(artistRepository.save(artist));
    }


    @Override
    public List<ArtistResponse> getAll() {
        return artistRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Override
    public ArtistResponse getById(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        return mapToResponse(artist);
    }

    public ArtistResponse updateImage(Long artistId, MultipartFile image) {

        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        // delete old
        if (artist.getImageUrl() != null) {
            fileStorageService.delete(artist.getImageUrl());
        }

        // upload new
        String newUrl =
                fileStorageService.upload(image, "artists/images");

        artist.setImageUrl(newUrl);

        return mapToResponse(artistRepository.save(artist));
    }

    @Override
    public void delete(Long artistId) {

        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        if (artist.getImageUrl() != null) {
            fileStorageService.delete(artist.getImageUrl());
        }

        artistRepository.delete(artist);
    }


    private Artist mapToArtist(ArtistRequest artistRequest) {
        return Artist.builder()
                .name(artistRequest.getName())
                .bio(artistRequest.getBio())
                .followersCount(0L)
                .build();
    }

    private ArtistResponse mapToResponse(Artist artist) {
        String streamingUrl = null;

        if (artist.getImageUrl() != null) {
            streamingUrl = secureFileService
                    .generateStreamingUrl(artist.getImageUrl());
        }
        return ArtistResponse.builder()
                .id(artist.getId())
                .name(artist.getName())
                .imageUrl(streamingUrl)
                .bio(artist.getBio())
                .build();
    }
}
