package com.example.musicstreamingapplication.artist.services;

import com.example.musicstreamingapplication.artist.dtos.FollowRequest;

public interface FollowService {
    void follow( FollowRequest request);
    void unfollow(FollowRequest request);
}
