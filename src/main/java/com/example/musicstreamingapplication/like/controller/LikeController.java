package com.example.musicstreamingapplication.like.controller;

import com.example.musicstreamingapplication.like.dtos.LikeRequest;
import com.example.musicstreamingapplication.like.dtos.LikeResponse;
import com.example.musicstreamingapplication.like.services.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {


    private final LikeService likeService;


    @PostMapping
    public ResponseEntity<LikeResponse> like(@RequestBody LikeRequest request) {
        return ResponseEntity.ok(likeService.like(request));
    }
    @DeleteMapping
    public ResponseEntity<Void> unlike(@RequestParam Long userId,
                                       @RequestParam Long trackId) {
        likeService.unlike(userId, trackId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LikeResponse>> userLikes(@PathVariable Long userId) {
        return ResponseEntity.ok(likeService.getUserLikes(userId));
    }
}
