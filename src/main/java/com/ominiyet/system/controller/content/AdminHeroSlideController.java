package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.HeroSlideRequest;
import com.ominiyet.system.dto.response.content.HeroSlideResponse;
import com.ominiyet.system.service.content.HeroSlideService;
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
@RequestMapping("/api/v1/admin/hero-slides")
@RequiredArgsConstructor
@Slf4j
public class AdminHeroSlideController {

    private final HeroSlideService heroSlideService;

    /**
     * Get all hero slides (Active and Inactive) for Host/Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<HeroSlideResponse>>> getAllSlides() {
        List<HeroSlideResponse> slides = heroSlideService.getAllSlides();
        return ResponseEntity.ok(ApiResponse.ok("All hero slides retrieved successfully.", slides));
    }

    /**
     * Get slide details by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSlideResponse>> getSlideById(@PathVariable UUID id) {
        HeroSlideResponse slide = heroSlideService.getSlideById(id);
        return ResponseEntity.ok(ApiResponse.ok("Hero slide retrieved successfully.", slide));
    }

    /**
     * Create a new hero slide with custom buttons and destination card.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSlideResponse>> createSlide(
            @Valid @RequestBody HeroSlideRequest request) {
        log.info("Admin creating hero slide: {}", request.getLabel());
        HeroSlideResponse response = heroSlideService.createSlide(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Hero slide created successfully.", response));
    }

    /**
     * Update an existing hero slide, including background image and button content.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSlideResponse>> updateSlide(
            @PathVariable UUID id,
            @Valid @RequestBody HeroSlideRequest request) {
        log.info("Admin updating hero slide ID: {}", id);
        HeroSlideResponse response = heroSlideService.updateSlide(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Hero slide updated successfully.", response));
    }

    /**
     * Delete a hero slide.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteSlide(@PathVariable UUID id) {
        log.info("Admin deleting hero slide ID: {}", id);
        heroSlideService.deleteSlide(id);
        return ResponseEntity.ok(ApiResponse.ok("Hero slide deleted successfully.", null));
    }

    /**
     * Quick toggle active status for a slide.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSlideResponse>> toggleActive(@PathVariable UUID id) {
        HeroSlideResponse response = heroSlideService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Hero slide is now " + (response.isActive() ? "Active" : "Inactive") + ".",
                response
        ));
    }

    /**
     * Reorder slides.
     */
    @PostMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderSlides(@RequestBody List<UUID> orderedIds) {
        heroSlideService.reorderSlides(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Slide display order updated successfully.", null));
    }
}
