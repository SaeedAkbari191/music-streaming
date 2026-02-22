package com.example.musicstreamingapplication.search.controller;

import com.example.musicstreamingapplication.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;

    @GetMapping
    public List<?> search(@RequestParam String q) {
        return searchService.search(q);
    }
}
