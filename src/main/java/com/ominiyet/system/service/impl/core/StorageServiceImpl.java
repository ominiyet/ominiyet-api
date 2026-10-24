package com.ominiyet.system.service.impl.core;

import com.ominiyet.system.service.core.StorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class StorageServiceImpl implements StorageService {

    private final S3Client s3Client;

    @Value("${r2.bucket-name:ozen-hub}")
    private String bucketName;

    @Value("${r2.public-url-base:https://pub-93110209c7254229a076cb2cd538c96c.r2.dev}")
    private String publicUrlBase;

    @Override
    public String uploadFile(MultipartFile file, String folder) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File cannot be empty");
        }

        String originalFilename = StringUtils.cleanPath(
                file.getOriginalFilename() != null ? file.getOriginalFilename() : "upload"
        );
        String extension = "";
        int dotIndex = originalFilename.lastIndexOf('.');
        if (dotIndex > 0) {
            extension = originalFilename.substring(dotIndex).toLowerCase();
        }

        String targetFolder = (folder != null && !folder.isBlank())
                ? folder.trim().replaceAll("^/+|/+$", "")
                : "images";
        String objectKey = targetFolder + "/" + UUID.randomUUID() + extension;

        try {
            String contentType = file.getContentType();
            if (contentType == null || contentType.isBlank()) {
                contentType = "application/octet-stream";
            }

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(objectKey)
                    .contentType(contentType)
                    .build();

            s3Client.putObject(putObjectRequest, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

            String cleanBase = publicUrlBase.replaceAll("/+$", "");
            String finalUrl = cleanBase + "/" + objectKey;
            log.info("Uploaded file successfully: {}", finalUrl);
            return finalUrl;
        } catch (IOException e) {
            log.error("Failed to read file input stream: {}", e.getMessage(), e);
            throw new RuntimeException("Could not upload file: " + e.getMessage());
        }
    }

    @Override
    public List<String> uploadFiles(List<MultipartFile> files, String folder) {
        if (files == null || files.isEmpty()) {
            return List.of();
        }
        List<String> urls = new ArrayList<>();
        for (MultipartFile file : files) {
            if (file != null && !file.isEmpty()) {
                try {
                    urls.add(uploadFile(file, folder));
                } catch (Exception e) {
                    log.error("Error uploading file in batch: {} - {}", file.getOriginalFilename(), e.getMessage());
                }
            }
        }
        return urls;
    }

    @Override
    public void deleteFile(String fileUrl) {
        if (fileUrl == null || fileUrl.isBlank()) return;
        try {
            String cleanBase = publicUrlBase.replaceAll("/+$", "");
            String objectKey = fileUrl.replace(cleanBase + "/", "");
            s3Client.deleteObject(DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(objectKey)
                    .build());
            log.info("Deleted file: {}", objectKey);
        } catch (Exception e) {
            log.warn("Failed to delete file from storage: {}", e.getMessage());
        }
    }
}
