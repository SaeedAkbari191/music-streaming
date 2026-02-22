package com.example.musicstreamingapplication.track.services;

import com.example.musicstreamingapplication.album.model.Album;
import com.example.musicstreamingapplication.album.repositories.AlbumRepository;
import com.example.musicstreamingapplication.media.worker.MediaProcessingWorker;
import com.example.musicstreamingapplication.search.repository.TrackSearchRepository;
import com.example.musicstreamingapplication.storage.service.FileStorageService;
import com.example.musicstreamingapplication.storage.service.SecureFileService;
import com.example.musicstreamingapplication.track.dtos.TrackResponse;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.model.TrackProcessingStatus;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TrackServiceImpl implements TrackService {

    private final TrackRepository trackRepository;
    private final AlbumRepository albumRepository;
    private final TrackSearchRepository trackSearchRepository;
    private final FileStorageService fileStorageService;
    private final SecureFileService secureFileService;
    private final MediaProcessingWorker mediaProcessingWorker;


    @Override
    @Transactional
    public TrackResponse create(
            String title,
            Integer duration,
            Long albumId,
            MultipartFile audio
    ) {

        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new RuntimeException("Album not found"));

        String objectName = fileStorageService.upload(audio, "tracks/audio");

        Integer nextTrackNumber =
                trackRepository.findMaxTrackNumberByAlbumId(albumId) + 1;

        Track track = Track.builder()
                .title(title)
                .duration(duration)
                .audioObjectName(objectName)
                .trackNumber(nextTrackNumber)
                .playCount(0L)
                .album(album)
                .processingStatus(TrackProcessingStatus.PROCESSING)
                .build();

        Track savedTrack = trackRepository.save(track);

        // send to background processing
        mediaProcessingWorker.process(savedTrack.getId(), objectName);

        return mapToResponse(savedTrack);
    }


    @Override
    public List<TrackResponse> getByAlbum(Long albumId) {
        return trackRepository.findByAlbumIdOrderByTrackNumber(albumId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Override
    public TrackResponse replaceAudio(Long trackId, MultipartFile audio) {

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));

        if (track.getAudioObjectName() != null)
            fileStorageService.delete(track.getAudioObjectName());

        String objectName =
                fileStorageService.upload(audio, "tracks/audio");

        track.setAudioObjectName(objectName);
        track.setProcessingStatus(TrackProcessingStatus.PROCESSING);

        Track saved = trackRepository.save(track);

        mediaProcessingWorker.process(saved.getId(), objectName);

        return mapToResponse(saved);
    }



    @Override
    public void delete(Long trackId) {

        Track track = trackRepository.findById(trackId)
                .orElseThrow(() -> new RuntimeException("Track not found"));

        if (track.getAudioObjectName() != null) {
            fileStorageService.delete(track.getAudioObjectName());
        }

        trackRepository.delete(track);
    }


    private TrackResponse mapToResponse(Track track) {
        String streamingUrl = null;

        if (track.getAudioObjectName() != null) {
            streamingUrl = secureFileService
                    .generateStreamingUrl(track.getAudioObjectName());
        }
        return TrackResponse.builder()
                .id(track.getId())
                .title(track.getTitle())
                .duration(track.getDuration())
                .audioUrl(streamingUrl)
                .trackNumber(track.getTrackNumber())
                .albumId(track.getAlbum().getId())
                .albumTitle(track.getAlbum().getTitle())
                .processingStatus(
                        track.getProcessingStatus() != null
                                ? track.getProcessingStatus().name()
                                : null
                )
                .thumbnailUrl(track.getThumbnailObjectName())
                .build();
    }
}
