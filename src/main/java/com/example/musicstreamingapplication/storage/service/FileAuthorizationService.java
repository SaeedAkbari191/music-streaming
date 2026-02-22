//package com.example.musicstreamingapplication.storage.service;
//
//import com.example.musicstreamingapplication.track.model.Track;
//import org.springframework.stereotype.Service;
//
//@Service
//public class FileAuthorizationService {
//
//    public void checkTrackAccess(Long userId, Track track) {
//
//        if (!track.getOwnerId().equals(userId)) {
//            throw new AccessDeniedException("No permission");
//        }
//    }
//}
