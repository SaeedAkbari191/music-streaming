package com.example.musicstreamingapplication.artist.controller;

import com.example.musicstreamingapplication.artist.dtos.ArtistResponse;
import com.example.musicstreamingapplication.artist.services.ArtistService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
public class ArtistController {
    private final ArtistService artistService;

    @PostMapping(consumes = "multipart/form-data")
    public ArtistResponse save(
            @RequestParam String name,
            @RequestParam String bio,
            @RequestParam MultipartFile image
    ) {
        return artistService.create(name, bio, image);
    }

    // UPDATE IMAGE (replace)
    @PutMapping(value = "/{id}/image", consumes = "multipart/form-data")
    public ArtistResponse updateImage(
            @PathVariable Long id,
            @RequestParam MultipartFile image
    ) {
        return artistService.updateImage(id, image);
    }

    // DELETE (image + entity)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        artistService.delete(id);
    }


    @GetMapping
    public List<ArtistResponse> getAll() {
        return artistService.getAll();
    }

    @GetMapping("/{id}")
    public ArtistResponse getById(@PathVariable Long id) {
        return artistService.getById(id);
    }

}
