package com.example.musicstreamingapplication.artist.controller;

import com.example.musicstreamingapplication.artist.dtos.FollowRequest;
import com.example.musicstreamingapplication.artist.services.FollowService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/follows")
@RequiredArgsConstructor
public class FollowController {

    private final FollowService followService;

    @PostMapping
    public void follow(@RequestBody FollowRequest request) {
        followService.follow(request);
    }

    @DeleteMapping
    public void unfollow(@RequestBody FollowRequest request) {
        followService.unfollow(request);
    }
}
