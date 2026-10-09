package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.RegionGuideRequest;
import com.ominiyet.system.dto.response.content.RegionGuideResponse;
import com.ominiyet.system.service.content.RegionGuideService;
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
@RequestMapping("/api/v1/admin/region-guides")
@RequiredArgsConstructor
@Slf4j
public class AdminRegionGuideController {

    private final RegionGuideService regionGuideService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<RegionGuideResponse>>> getAllRegionGuides() {
        List<RegionGuideResponse> regions = regionGuideService.getAllRegionGuides();
        return ResponseEntity.ok(ApiResponse.ok("All region guides retrieved successfully.", regions));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RegionGuideResponse>> getRegionGuideById(@PathVariable UUID id) {
        RegionGuideResponse response = regionGuideService.getRegionGuideById(id);
        return ResponseEntity.ok(ApiResponse.ok("Region guide retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RegionGuideResponse>> createRegionGuide(
            @Valid @RequestBody RegionGuideRequest request) {
        log.info("Admin creating region guide: {}", request.getName());
        RegionGuideResponse response = regionGuideService.createRegionGuide(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Region guide created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RegionGuideResponse>> updateRegionGuide(
            @PathVariable UUID id,
            @Valid @RequestBody RegionGuideRequest request) {
        log.info("Admin updating region guide ID {}: {}", id, request.getName());
        RegionGuideResponse response = regionGuideService.updateRegionGuide(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Region guide updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteRegionGuide(@PathVariable UUID id) {
        log.info("Admin deleting region guide ID: {}", id);
        regionGuideService.deleteRegionGuide(id);
        return ResponseEntity.ok(ApiResponse.ok("Region guide deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RegionGuideResponse>> toggleActive(@PathVariable UUID id) {
        RegionGuideResponse response = regionGuideService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Region guide visibility toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderRegionGuides(@RequestBody List<UUID> ids) {
        regionGuideService.reorderRegionGuides(ids);
        return ResponseEntity.ok(ApiResponse.ok("Region guides reordered successfully.", null));
    }
}
