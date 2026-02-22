package com.example.musicstreamingapplication.track.model;

import com.example.musicstreamingapplication.album.model.Album;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tracks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    // مدت زمان به ثانیه
    private Integer duration;


    // ترتیب ترک داخل آلبوم
    private Integer trackNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id", nullable = false)
    private Album album;

    @Column(nullable = false)
    private Long playCount = 0L;

    @Enumerated(EnumType.STRING)
    private TrackProcessingStatus processingStatus;

    private Integer bitrate;
    private Integer sampleRate;
    private String thumbnailObjectName;

    private String audioObjectName;

}
