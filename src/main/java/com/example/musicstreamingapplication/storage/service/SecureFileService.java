package com.example.musicstreamingapplication.storage.service;

import io.minio.GetObjectArgs;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class SecureFileService {

    private final MinioClient minioClient;

    @Value("${minio.bucket}")
    private String bucket;

    public String generateStreamingUrl(String objectName) {

        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(bucket)
                            .object(objectName)
                            .expiry(60 * 5) // 5 دقیقه
                            .build()
            );
        } catch (Exception e) {
            throw new RuntimeException("Cannot generate streaming URL", e);
        }
    }

    public InputStream streamObject(String objectName, String rangeHeader) {

        try {

            GetObjectArgs.Builder builder = GetObjectArgs.builder()
                    .bucket(bucket)
                    .object(objectName);

            if (rangeHeader != null && rangeHeader.startsWith("bytes=")) {

                String[] ranges = rangeHeader.replace("bytes=", "").split("-");

                long start = Long.parseLong(ranges[0]);
                long end = ranges.length > 1 && !ranges[1].isEmpty()
                        ? Long.parseLong(ranges[1])
                        : -1;

                if (end >= 0) {
                    builder.offset(start).length(end - start + 1);
                } else {
                    builder.offset(start);
                }
            }

            return minioClient.getObject(builder.build());

        } catch (Exception e) {
            throw new RuntimeException("Streaming failed", e);
        }
    }

}
