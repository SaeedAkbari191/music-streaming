package com.example.musicstreamingapplication.album.services;

import com.example.musicstreamingapplication.album.dtos.AlbumResponse;
import com.example.musicstreamingapplication.album.model.Album;
import com.example.musicstreamingapplication.album.repositories.AlbumRepository;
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
public class AlbumServiceImpl implements AlbumService {

    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final FileStorageService fileStorageService;
    private final SecureFileService secureFileService;

    @Override
    @Transactional
    public AlbumResponse create(
            String title,
            Integer releaseYear,
            Long artistId,
            MultipartFile cover
    ) {

        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new RuntimeException("Artist not found"));

        String coverUrl =
                fileStorageService.upload(cover, "albums/covers");

        Album album = Album.builder()
                .title(title)
                .releaseYear(releaseYear)
                .coverImageUrl(coverUrl)
                .artist(artist)
                .build();

        return mapToResponse(albumRepository.save(album));
    }


    @Override
    public List<AlbumResponse> getAll() {
        return albumRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AlbumResponse> getByArtist(Long artistId) {
        return albumRepository.findByArtistId(artistId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AlbumResponse updateCover(Long albumId, MultipartFile cover) {

        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        if (album.getCoverImageUrl() != null) {
            fileStorageService.delete(album.getCoverImageUrl());
        }

        String newUrl =
                fileStorageService.upload(cover, "albums/covers");

        album.setCoverImageUrl(newUrl);

        return mapToResponse(albumRepository.save(album));
    }

    @Override
    public void delete(Long albumId) {

        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        if (album.getCoverImageUrl() != null) {
            fileStorageService.delete(album.getCoverImageUrl());
        }

        albumRepository.delete(album);
    }


    private AlbumResponse mapToResponse(Album album) {
        String streamingUrl = null;

        if (album.getCoverImageUrl() != null) {
            streamingUrl = secureFileService
                    .generateStreamingUrl(album.getCoverImageUrl());
        }
        return AlbumResponse.builder()
                .id(album.getId())
                .title(album.getTitle())
                .releaseYear(album.getReleaseYear())
                .coverImageUrl(streamingUrl)
                .artistId(album.getArtist().getId())
                .artistName(album.getArtist().getName())
                .build();
    }
}
