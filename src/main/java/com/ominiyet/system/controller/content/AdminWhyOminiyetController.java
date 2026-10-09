package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.WhyOminiyetFeatureRequest;
import com.ominiyet.system.dto.request.content.WhyOminiyetSectionRequest;
import com.ominiyet.system.dto.response.content.WhyOminiyetFeatureResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetSectionResponse;
import com.ominiyet.system.service.content.WhyOminiyetService;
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
@RequestMapping("/api/v1/admin/why-ominiyet")
@RequiredArgsConstructor
@Slf4j
public class AdminWhyOminiyetController {

    private final WhyOminiyetService whyOminiyetService;

    /**
     * Get all Why Ominiyet content (section configuration + all active/inactive feature cards) for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhyOminiyetResponse>> getAdminData() {
        WhyOminiyetResponse response = whyOminiyetService.getAdminData();
        return ResponseEntity.ok(ApiResponse.ok("Why Ominiyet admin content retrieved successfully.", response));
    }

    /**
     * Update section header, tagline, subheading, badge, and images.
     */
    @PutMapping("/section")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhyOminiyetSectionResponse>> updateSection(
            @Valid @RequestBody WhyOminiyetSectionRequest request) {
        log.info("Admin updating Why Ominiyet section configuration");
        WhyOminiyetSectionResponse response = whyOminiyetService.updateSection(request);
        return ResponseEntity.ok(ApiResponse.ok("Why Ominiyet section configuration updated successfully.", response));
    }

    /**
     * Create a new feature card.
     */
    @PostMapping("/features")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhyOminiyetFeatureResponse>> createFeature(
            @Valid @RequestBody WhyOminiyetFeatureRequest request) {
        log.info("Admin creating Why Ominiyet feature: {}", request.getTitle());
        WhyOminiyetFeatureResponse response = whyOminiyetService.createFeature(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Feature card created successfully.", response));
    }

    /**
     * Update an existing feature card.
     */
    @PutMapping("/features/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhyOminiyetFeatureResponse>> updateFeature(
            @PathVariable UUID id,
            @Valid @RequestBody WhyOminiyetFeatureRequest request) {
        log.info("Admin updating Why Ominiyet feature: {}", id);
        WhyOminiyetFeatureResponse response = whyOminiyetService.updateFeature(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Feature card updated successfully.", response));
    }

    /**
     * Delete a feature card.
     */
    @DeleteMapping("/features/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteFeature(@PathVariable UUID id) {
        log.info("Admin deleting Why Ominiyet feature: {}", id);
        whyOminiyetService.deleteFeature(id);
        return ResponseEntity.ok(ApiResponse.ok("Feature card deleted successfully.", null));
    }

    /**
     * Toggle active state of a feature card.
     */
    @PatchMapping("/features/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhyOminiyetFeatureResponse>> toggleActive(@PathVariable UUID id) {
        WhyOminiyetFeatureResponse response = whyOminiyetService.toggleFeatureActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Feature card visibility toggled.", response));
    }

    /**
     * Reorder feature cards.
     */
    @PutMapping("/features/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderFeatures(@RequestBody List<UUID> orderedIds) {
        whyOminiyetService.reorderFeatures(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Feature order updated successfully.", null));
    }
}
