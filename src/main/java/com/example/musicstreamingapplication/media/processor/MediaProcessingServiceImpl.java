package com.example.musicstreamingapplication.media.processor;

import com.example.musicstreamingapplication.media.metadata.AudioMetadata;
import com.example.musicstreamingapplication.media.metadata.AudioMetadataExtractor;
import com.example.musicstreamingapplication.media.thumbnail.ThumbnailService;
import com.example.musicstreamingapplication.media.validation.AudioValidationService;
import com.example.musicstreamingapplication.track.model.Track;
import com.example.musicstreamingapplication.track.model.TrackProcessingStatus;
import com.example.musicstreamingapplication.track.repositories.TrackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MediaProcessingServiceImpl implements MediaProcessingService {

    private final TrackRepository trackRepository;
    private final AudioMetadataExtractor metadataExtractor;
    private final AudioValidationService validationService;
    private final ThumbnailService thumbnailService;

    @Transactional
    @Override
    public void processTrack(Long trackId, String objectName) {

        Track track = trackRepository.findById(trackId)
                .orElseThrow();

        try {

            AudioMetadata metadata =
                    metadataExtractor.extract(objectName);

            validationService.validate(metadata);

            String thumbnail =
                    thumbnailService.generate(objectName);

            track.setBitrate(metadata.getBitrate());
            track.setSampleRate(metadata.getSampleRate());
            track.setThumbnailObjectName(thumbnail);
            track.setProcessingStatus(TrackProcessingStatus.READY);

            trackRepository.save(track);

        } catch (Exception e) {

            track.setProcessingStatus(TrackProcessingStatus.FAILED);
            trackRepository.save(track);
        }
    }
}
