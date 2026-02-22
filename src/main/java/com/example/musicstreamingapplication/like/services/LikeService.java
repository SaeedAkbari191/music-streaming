package com.example.musicstreamingapplication.like.services;

import com.example.musicstreamingapplication.like.dtos.LikeRequest;
import com.example.musicstreamingapplication.like.dtos.LikeResponse;

import java.util.List;

public interface LikeService {


    LikeResponse like(LikeRequest request);


    void unlike(Long userId, Long trackId);


    List<LikeResponse> getUserLikes(Long userId);
}