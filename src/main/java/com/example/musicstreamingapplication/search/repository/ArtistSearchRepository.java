package com.example.musicstreamingapplication.search.repository;

import com.example.musicstreamingapplication.search.document.ArtistDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ArtistSearchRepository extends ElasticsearchRepository<ArtistDocument, Long> {

    List<ArtistDocument> findByNameContaining(String keyword);
}
