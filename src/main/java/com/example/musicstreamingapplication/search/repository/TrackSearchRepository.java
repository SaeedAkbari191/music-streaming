package com.example.musicstreamingapplication.search.repository;

import com.example.musicstreamingapplication.search.document.TrackDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackSearchRepository
        extends ElasticsearchRepository<TrackDocument, Long> {

}
