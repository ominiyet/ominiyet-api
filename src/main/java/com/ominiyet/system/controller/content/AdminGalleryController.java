package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.GalleryBatchCreateRequest;
import com.ominiyet.system.dto.request.content.GalleryImageRequest;
import com.ominiyet.system.dto.response.content.GalleryImageResponse;
import com.ominiyet.system.service.content.GalleryImageService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/gallery")
@RequiredArgsConstructor
@Slf4j
public class AdminGalleryController {

    private final GalleryImageService galleryImageService;

    /**
     * Get all gallery images for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<GalleryImageResponse>>> getAllImages() {
        List<GalleryImageResponse> images = galleryImageService.getAllImages();
        return ResponseEntity.ok(ApiResponse.ok("All gallery images retrieved successfully.", images));
    }

    /**
     * Get gallery image by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<GalleryImageResponse>> getImageById(@PathVariable UUID id) {
        GalleryImageResponse response = galleryImageService.getImageById(id);
        return ResponseEntity.ok(ApiResponse.ok("Gallery image retrieved successfully.", response));
    }

    /**
     * Create single gallery image.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<GalleryImageResponse>> createImage(
            @Valid @RequestBody GalleryImageRequest request) {
        log.info("Admin creating single gallery image: {}", request.getImageUrl());
        GalleryImageResponse response = galleryImageService.createImage(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Gallery image created successfully.", response));
    }

    /**
     * Create multiple gallery images at once (bulk upload).
     */
    @PostMapping("/batch")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<GalleryImageResponse>>> createBatchImages(
            @Valid @RequestBody GalleryBatchCreateRequest request) {
        log.info("Admin saving batch of {} gallery images", request.getImageUrls().size());
        List<GalleryImageResponse> saved = galleryImageService.createBatchImages(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Gallery images added successfully.", saved));
    }

    /**
     * Update existing gallery image.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<GalleryImageResponse>> updateImage(
            @PathVariable UUID id,
            @Valid @RequestBody GalleryImageRequest request) {
        log.info("Admin updating gallery image ID: {}", id);
        GalleryImageResponse response = galleryImageService.updateImage(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Gallery image updated successfully.", response));
    }

    /**
     * Delete gallery image.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteImage(@PathVariable UUID id) {
        log.info("Admin deleting gallery image ID: {}", id);
        galleryImageService.deleteImage(id);
        return ResponseEntity.ok(ApiResponse.ok("Gallery image deleted successfully.", null));
    }

    /**
     * Toggle visibility of gallery image.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<GalleryImageResponse>> toggleActive(@PathVariable UUID id) {
        GalleryImageResponse response = galleryImageService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Gallery image visibility toggled successfully.", response));
    }

    /**
     * Reorder gallery images.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderImages(@RequestBody List<UUID> imageIds) {
        galleryImageService.reorderImages(imageIds);
        return ResponseEntity.ok(ApiResponse.ok("Gallery images reordered successfully.", null));
    }
}
