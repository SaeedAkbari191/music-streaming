package com.example.musicstreamingapplication.search.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "tracks", createIndex = false)
public class TrackDocument {

    @Id
    private Long id;

    private String title;

    private String albumTitle;

    private String artistName;

    private Long playCount;
}
