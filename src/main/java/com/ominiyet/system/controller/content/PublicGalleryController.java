package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.GalleryPageResponse;
import com.ominiyet.system.service.content.GalleryImageService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/gallery")
@RequiredArgsConstructor
public class PublicGalleryController {

    private final GalleryImageService galleryImageService;

    /**
     * Get paginated active gallery images for public website with scroll-down pagination.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<GalleryPageResponse>> getActiveImages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        GalleryPageResponse response = galleryImageService.getActiveImages(page, size);
        return ResponseEntity.ok(ApiResponse.ok("Gallery images retrieved successfully.", response));
    }
}
