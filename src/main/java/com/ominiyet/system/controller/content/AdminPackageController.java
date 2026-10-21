package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.TourPackageRequest;
import com.ominiyet.system.dto.response.content.TourPackageResponse;
import com.ominiyet.system.service.content.TourPackageService;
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
@RequestMapping("/api/v1/admin/packages")
@RequiredArgsConstructor
@Slf4j
public class AdminPackageController {

    private final TourPackageService tourPackageService;

    /**
     * Get all packages (Active and Inactive) for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<TourPackageResponse>>> getAllPackages() {
        List<TourPackageResponse> packages = tourPackageService.getAllPackages();
        return ResponseEntity.ok(ApiResponse.ok("All tour packages retrieved successfully.", packages));
    }

    /**
     * Get package by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourPackageResponse>> getPackageById(@PathVariable UUID id) {
        TourPackageResponse response = tourPackageService.getPackageById(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour package retrieved successfully.", response));
    }

    /**
     * Create a new package.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourPackageResponse>> createPackage(
            @Valid @RequestBody TourPackageRequest request) {
        log.info("Admin creating tour package: {}", request.getTitle());
        TourPackageResponse response = tourPackageService.createPackage(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Tour package created successfully.", response));
    }

    /**
     * Update an existing package.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourPackageResponse>> updatePackage(
            @PathVariable UUID id,
            @Valid @RequestBody TourPackageRequest request) {
        log.info("Admin updating tour package ID {}: {}", id, request.getTitle());
        TourPackageResponse response = tourPackageService.updatePackage(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Tour package updated successfully.", response));
    }

    /**
     * Delete package by ID.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deletePackage(@PathVariable UUID id) {
        log.info("Admin deleting tour package ID: {}", id);
        tourPackageService.deletePackage(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour package deleted successfully.", null));
    }

    /**
     * Toggle active status.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourPackageResponse>> toggleActive(@PathVariable UUID id) {
        TourPackageResponse response = tourPackageService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Tour package status changed to " + (response.isActive() ? "Active" : "Inactive"),
                response
        ));
    }

    /**
     * Reorder tour packages.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderPackages(@RequestBody List<UUID> orderedIds) {
        tourPackageService.reorderPackages(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Tour packages reordered successfully.", null));
    }
}
