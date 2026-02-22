package com.example.musicstreamingapplication.play.controller;

import com.example.musicstreamingapplication.play.dtos.PlayRequest;
import com.example.musicstreamingapplication.play.dtos.PlayResponse;
import com.example.musicstreamingapplication.play.services.PlayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plays")
@RequiredArgsConstructor
public class PlayController {


    private final PlayService playService;


    @PostMapping
    public ResponseEntity<PlayResponse> play(@RequestBody PlayRequest request) {
        return ResponseEntity.ok(playService.play(request));
    }


    @GetMapping("/history/{userId}")
    public ResponseEntity<List<PlayResponse>> history(@PathVariable Long userId) {
        return ResponseEntity.ok(playService.getUserHistory(userId));
    }
}
