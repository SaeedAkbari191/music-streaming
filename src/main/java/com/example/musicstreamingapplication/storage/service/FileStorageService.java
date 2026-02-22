package com.example.musicstreamingapplication.storage.service;

import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileStorageService {

    private final MinioClient minioClient;

    @Value("${minio.bucket}")
    private String bucket;

    @Value("${minio.url}")
    private String minioUrl;   // http://localhost:9000

    public String upload(MultipartFile file, String folder) {

        try {

            String filename =
                    UUID.randomUUID() + "-" + file.getOriginalFilename();

            String objectName = folder + "/" + filename;

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucket)
                            .object(objectName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );

            // فقط object name برگردان
            return objectName;

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }


    // ✅ NEW — delete file from MinIO
    public void delete(String fileUrl) {

        try {

            String baseUrl = minioUrl + "/" + bucket + "/";
            String objectName = fileUrl.replace(baseUrl, "");

            minioClient.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(bucket)
                            .object(objectName)
                            .build()
            );

        } catch (Exception e) {
            throw new RuntimeException("File delete failed", e);
        }
    }
}
