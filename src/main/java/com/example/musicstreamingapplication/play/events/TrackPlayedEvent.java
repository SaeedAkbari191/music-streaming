package com.example.musicstreamingapplication.play.events;

public record TrackPlayedEvent(
        Long trackId,
        Long newPlayCount
) {}
