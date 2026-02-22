package com.example.musicstreamingapplication.search.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "artists", createIndex = false)
public class ArtistDocument {

    @Id
    private Long id;

    private String name;

    private String bio;
}
