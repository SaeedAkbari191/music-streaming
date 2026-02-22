package com.example.musicstreamingapplication.artist.services;

import com.example.musicstreamingapplication.artist.dtos.FollowRequest;
import com.example.musicstreamingapplication.artist.model.Artist;
import com.example.musicstreamingapplication.artist.model.Follow;
import com.example.musicstreamingapplication.artist.repositories.ArtistRepository;
import com.example.musicstreamingapplication.artist.repositories.FollowRepository;
import com.example.musicstreamingapplication.user.model.User;
import com.example.musicstreamingapplication.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FollowServiceImpl implements FollowService {

    private final FollowRepository followRepository;
    private final UserRepository userRepository;
    private final ArtistRepository artistRepository;

    @Override
    public void follow(FollowRequest request) {

        if (followRepository.existsByUserIdAndArtistId(
                request.getUserId(), request.getArtistId())) {
            return;
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow();

        Artist artist = artistRepository.findById(request.getArtistId())
                .orElseThrow();

        Follow follow = Follow.builder()
                .user(user)
                .artist(artist)
                .followedAt(LocalDateTime.now())
                .build();

        followRepository.save(follow);

        artist.setFollowersCount(
                artist.getFollowersCount() + 1
        );
    }

    @Override
    public void unfollow(FollowRequest request) {

        Follow follow = followRepository
                .findByUserIdAndArtistId(
                        request.getUserId(),
                        request.getArtistId()
                )
                .orElseThrow();

        followRepository.delete(follow);

        Artist artist = follow.getArtist();
        artist.setFollowersCount(
                artist.getFollowersCount() - 1
        );
    }
}

