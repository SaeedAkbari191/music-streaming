package com.example.musicstreamingapplication.play.services;

import com.example.musicstreamingapplication.play.dtos.PlayRequest;
import com.example.musicstreamingapplication.play.dtos.PlayResponse;

import java.util.List;

public interface PlayService {


    PlayResponse play(PlayRequest request);


    List<PlayResponse> getUserHistory(Long userId);
}