package com.example.musicstreamingapplication.artist.repositories;

import com.example.musicstreamingapplication.artist.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowRepository extends JpaRepository<Follow, Long> {

    boolean existsByUserIdAndArtistId(Long userId, Long artistId);

    Optional<Follow> findByUserIdAndArtistId(Long userId, Long artistId);

    List<Follow> findAllByUserId(Long userId);

    List<Follow> findAllByArtistId(Long artistId);
}
