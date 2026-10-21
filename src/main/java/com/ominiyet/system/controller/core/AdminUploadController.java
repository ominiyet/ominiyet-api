package com.ominiyet.system.controller.core;

import com.ominiyet.system.service.core.StorageService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/uploads")
@Slf4j
public class AdminUploadController {

    private final StorageService storageService;

    public AdminUploadController(StorageService storageService) {
        this.storageService = storageService;
    }

    /**
     * Upload a single image file.
     */
    @PostMapping(value = "/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", required = false, defaultValue = "images") String folder) {
        log.info("Admin uploading single image: {} to folder: {}", file.getOriginalFilename(), folder);
        String url = storageService.uploadFile(file, folder);
        return ResponseEntity.ok(ApiResponse.ok("Image uploaded successfully.", Map.of("url", url)));
    }

    /**
     * Upload a single video file to R2.
     */
    @PostMapping(value = "/video", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadVideo(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", required = false, defaultValue = "videos") String folder) {
        log.info("Admin uploading single video: {} to folder: {}", file.getOriginalFilename(), folder);
        String url = storageService.uploadFile(file, folder);
        return ResponseEntity.ok(ApiResponse.ok("Video uploaded successfully.", Map.of("url", url)));
    }

    /**
     * Upload multiple image files.
     */
    @PostMapping(value = "/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, List<String>>>> uploadImages(
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam(value = "folder", required = false, defaultValue = "images") String folder) {
        log.info("Admin uploading {} images to folder: {}", files.size(), folder);
        List<String> urls = storageService.uploadFiles(files, folder);
        return ResponseEntity.ok(ApiResponse.ok("Images uploaded successfully.", Map.of("urls", urls)));
    }
}
