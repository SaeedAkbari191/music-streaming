package com.example.musicstreamingapplication.album.controller;

import com.example.musicstreamingapplication.album.dtos.AlbumResponse;
import com.example.musicstreamingapplication.album.services.AlbumService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
@RequiredArgsConstructor
public class AlbumController {

    private final AlbumService albumService;

    // CREATE
    @PostMapping(consumes = "multipart/form-data")
    public AlbumResponse create(
            @RequestParam String title,
            @RequestParam Integer releaseYear,
            @RequestParam Long artistId,
            @RequestParam MultipartFile cover
    ) {
        return albumService.create(title, releaseYear, artistId, cover);
    }

    // REPLACE COVER
    @PutMapping(value = "/{id}/cover", consumes = "multipart/form-data")
    public AlbumResponse updateCover(
            @PathVariable Long id,
            @RequestParam MultipartFile cover
    ) {
        return albumService.updateCover(id, cover);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        albumService.delete(id);
    }

    // READ
    @GetMapping
    public List<AlbumResponse> getAll() {
        return albumService.getAll();
    }

    @GetMapping("/artist/{artistId}")
    public List<AlbumResponse> getByArtist(@PathVariable Long artistId) {
        return albumService.getByArtist(artistId);
    }
}
