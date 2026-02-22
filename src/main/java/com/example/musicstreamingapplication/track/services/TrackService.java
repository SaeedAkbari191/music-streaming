package com.example.musicstreamingapplication.track.services;

import com.example.musicstreamingapplication.track.dtos.TrackResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

public interface TrackService {

    TrackResponse create(String title,
                         Integer duration,
                         Long albumId,
                         MultipartFile audio);

    List<TrackResponse> getByAlbum(Long albumId);

    TrackResponse replaceAudio(Long trackId, MultipartFile audio);

    void delete(Long trackId);


}
