package com.example.musicstreamingapplication.like.repositories;

import com.example.musicstreamingapplication.like.model.Like;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LikeRepository extends JpaRepository<Like, Long> {


    boolean existsByUserIdAndTrackId(Long userId, Long trackId);


    List<Like> findByUserId(Long userId);


    long countByTrackId(Long trackId);
}
