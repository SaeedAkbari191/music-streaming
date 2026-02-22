package com.example.musicstreamingapplication.like.services;

import com.example.musicstreamingapplication.like.dtos.LikeRequest;
import com.example.musicstreamingapplication.like.dtos.LikeResponse;
import com.example.musicstreamingapplication.like.model.Like;
import com.example.musicstreamingapplication.like.repositories.LikeRepository;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LikeServiceImpl implements LikeService {


    private final LikeRepository likeRepository;
    private final UserRepository userRepository;
    private final TrackRepository trackRepository;


    @Override
    public LikeResponse like(LikeRequest request) {


        if (likeRepository.existsByUserIdAndTrackId(request.getUserId(), request.getTrackId())) {
            throw new RuntimeException("Track already liked");
        }


        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Track track = trackRepository.findById(request.getTrackId())
                .orElseThrow(() -> new RuntimeException("Track not found"));


        Like like = Like.builder()
                .user(user)
                .track(track)
                .likedAt(LocalDateTime.now())
                .build();


        Like saved = likeRepository.save(like);


        return LikeResponse.builder()
                .id(saved.getId())
                .userId(user.getId())
                .trackId(track.getId())
                .trackTitle(track.getTitle())
                .likedAt(saved.getLikedAt())
                .build();
    }

    @Override
    public void unlike(Long userId, Long trackId) {
        Like like = likeRepository.findAll()
                .stream()
                .filter(l -> l.getUser().getId().equals(userId)
                        && l.getTrack().getId().equals(trackId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Like not found"));


        likeRepository.delete(like);
    }

    @Override
    public List<LikeResponse> getUserLikes(Long userId) {
        return likeRepository.findByUserId(userId)
                .stream()
                .map(l -> LikeResponse.builder()
                        .id(l.getId())
                        .userId(l.getUser().getId())
                        .trackId(l.getTrack().getId())
                        .trackTitle(l.getTrack().getTitle())
                        .likedAt(l.getLikedAt())
                        .build())
                .toList();
    }
}
