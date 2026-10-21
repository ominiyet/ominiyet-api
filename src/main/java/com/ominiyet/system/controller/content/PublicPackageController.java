package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.TourPackageResponse;
import com.ominiyet.system.service.content.TourPackageService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/packages")
@RequiredArgsConstructor
@Slf4j
public class PublicPackageController {

    private final TourPackageService tourPackageService;

    /**
     * Get all active packages sorted by display order.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<TourPackageResponse>>> getActivePackages() {
        List<TourPackageResponse> packages = tourPackageService.getActivePackages();
        return ResponseEntity.ok(ApiResponse.ok("Active tour packages retrieved successfully.", packages));
    }

    /**
     * Get package by ID or slug (e.g. /api/v1/public/packages/cultural-triangle-heritage).
     */
    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<TourPackageResponse>> getPackage(@PathVariable String idOrSlug) {
        TourPackageResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = tourPackageService.getPackageById(id);
        } catch (IllegalArgumentException e) {
            response = tourPackageService.getPackageBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Tour package retrieved successfully.", response));
    }
}
