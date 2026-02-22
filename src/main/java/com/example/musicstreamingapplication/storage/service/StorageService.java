package com.example.musicstreamingapplication.storage.service;

import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.StatObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class StorageService {

    private final MinioClient minioClient;

    @Value("${minio.bucket}")
    private String bucket;

    public long getFileSize(String objectName) {
        try {
            return minioClient
                    .statObject(
                            StatObjectArgs.builder()
                                    .bucket(bucket)
                                    .object(objectName)
                                    .build()
                    )
                    .size();
        } catch (Exception e) {
            throw new RuntimeException("Cannot read file size", e);
        }
    }

    public InputStream getObject(
            String objectName,
            long offset,
            long length
    ) {
        try {

            GetObjectArgs.Builder builder =
                    GetObjectArgs.builder()
                            .bucket(bucket)
                            .object(objectName)
                            .offset(offset);

            if (length > 0) {
                builder.length(length);
                return minioClient.getObject(builder.build());
            } else {
                return minioClient.getObject(builder.build());
            }

        } catch (Exception e) {
            throw new RuntimeException("Cannot stream object", e);
        }
    }
}

