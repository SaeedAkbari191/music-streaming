package com.example.musicstreamingapplication.search.listeners;

import com.example.musicstreamingapplication.play.events.TrackPlayedEvent;
import com.example.musicstreamingapplication.search.document.TrackDocument;
import com.example.musicstreamingapplication.search.repository.TrackSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Component
@RequiredArgsConstructor
public class TrackSearchSyncListener {

    private final TrackSearchRepository trackSearchRepository;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleTrackPlayed(TrackPlayedEvent event) {

        TrackDocument document = trackSearchRepository
                .findById(event.trackId())
                .orElseThrow(() -> new RuntimeException("Track document not found"));

        document.setPlayCount(event.newPlayCount());

        trackSearchRepository.save(document);
    }
}
