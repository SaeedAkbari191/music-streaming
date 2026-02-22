package com.example.musicstreamingapplication.search.service;

import co.elastic.clients.elasticsearch._types.query_dsl.FunctionBoostMode;
import com.example.musicstreamingapplication.search.document.ArtistDocument;
import com.example.musicstreamingapplication.search.document.TrackDocument;
import com.example.musicstreamingapplication.search.repository.ArtistSearchRepository;
import com.example.musicstreamingapplication.search.repository.TrackSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    @Override
    public List<TrackDocument> search(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q
                        .functionScore(fs -> fs
                                .query(inner -> inner
                                        .bool(b -> b
                                                .should(s -> s
                                                        .multiMatch(mm -> mm
                                                                .query(keyword)
                                                                .fields(
                                                                        "title^3",
                                                                        "artistName^2",
                                                                        "albumTitle"
                                                                )
                                                                .fuzziness("AUTO")
                                                        )
                                                )
                                                .should(s -> s
                                                        .match(m -> m
                                                                .field("title.autocomplete")
                                                                .query(keyword)
                                                        )
                                                )
                                        )
                                )
                                .functions(f -> f
                                        .fieldValueFactor(v -> v
                                                .field("playCount")
                                                .factor(0.01)
                                        )
                                )
                                .boostMode(FunctionBoostMode.Sum)
                        )
                )
                .build();

        return elasticsearchOperations.search(query, TrackDocument.class)
                .stream()
                .map(hit -> hit.getContent())
                .toList();
    }
}
