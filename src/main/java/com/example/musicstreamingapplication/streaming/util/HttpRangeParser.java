package com.example.musicstreamingapplication.streaming.util;

public class HttpRangeParser {

    public static long[] parse(
            String range,
            long fileSize
    ) {

        if (range == null || !range.startsWith("bytes="))
            return new long[]{0, fileSize - 1};

        String[] parts =
                range.replace("bytes=", "").split("-");

        long start = Long.parseLong(parts[0]);

        long end =
                parts.length > 1 && !parts[1].isEmpty()
                        ? Long.parseLong(parts[1])
                        : fileSize - 1;

        return new long[]{start, end};
    }
}

