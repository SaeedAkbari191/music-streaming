package com.example.musicstreamingapplication.play.services;

import com.example.musicstreamingapplication.play.dtos.PlayRequest;
import com.example.musicstreamingapplication.play.dtos.PlayResponse;
import com.example.musicstreamingapplication.play.events.TrackPlayedEvent;
import com.example.musicstreamingapplication.play.model.PlayHistory;
import com.example.musicstreamingapplication.play.repositories.PlayHistoryRepository;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PlayServiceImpl implements PlayService {


    private final PlayHistoryRepository playHistoryRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;
    private final ApplicationEventPublisher eventPublisher;


    @Override
    public PlayResponse play(PlayRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Track track = trackRepository.findById(request.getTrackId())
                .orElseThrow(() -> new RuntimeException("Track not found"));

        // increment play count in DB
        track.setPlayCount(track.getPlayCount() + 1);

        // publish event for Elasticsearch sync
        eventPublisher.publishEvent(
                new TrackPlayedEvent(
                        track.getId(),
                        track.getPlayCount()
                )
        );

        PlayHistory history = PlayHistory.builder()
                .user(user)
                .track(track)
                .playedAt(LocalDateTime.now())
                .build();

        PlayHistory saved = playHistoryRepository.save(history);

        return PlayResponse.builder()
                .id(saved.getId())
                .userId(user.getId())
                .trackId(track.getId())
                .trackTitle(track.getTitle())
                .playedAt(saved.getPlayedAt())
                .build();
    }


//    @Override
//    public PlayResponse play(PlayRequest request) {
//
//        User user = userRepository.findById(request.getUserId())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Track track = trackRepository.findById(request.getTrackId())
//                .orElseThrow(() -> new RuntimeException("Track not found"));
//
//        TrackDocument trackDocument = tSearchRepository.findById(request.getTrackId())
//                .orElseThrow(() -> new RuntimeException("Track not found"));
//        trackDocument.setPlayCount(track.getPlayCount() + 1);
//

    /// / increment play count
//        track.setPlayCount(track.getPlayCount() + 1);
//
//        PlayHistory history = PlayHistory.builder()
//                .user(user)
//                .track(track)
//                .playedAt(LocalDateTime.now())
//                .build();
//
//
//        PlayHistory saved = playHistoryRepository.save(history);
//
//
//        return PlayResponse.builder()
//                .id(saved.getId())
//                .userId(user.getId())
//                .trackId(track.getId())
//                .trackTitle(track.getTitle())
//                .playedAt(saved.getPlayedAt())
//                .build();
//    }
    @Override
    public List<PlayResponse> getUserHistory(Long userId) {
        return playHistoryRepository.findByUserIdOrderByPlayedAtDesc(userId)
                .stream()
                .map(h -> PlayResponse.builder()
                        .id(h.getId())
                        .userId(h.getUser().getId())
                        .trackId(h.getTrack().getId())
                        .trackTitle(h.getTrack().getTitle())
                        .playedAt(h.getPlayedAt())
                        .build())
                .toList();
    }

}
