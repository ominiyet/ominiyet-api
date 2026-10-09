package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.UnmissableSpotRequest;
import com.ominiyet.system.dto.response.content.UnmissableSpotResponse;
import com.ominiyet.system.service.content.UnmissableSpotService;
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
@RequestMapping("/api/v1/admin/unmissable-spots")
@RequiredArgsConstructor
@Slf4j
public class AdminUnmissableSpotController {

    private final UnmissableSpotService unmissableSpotService;

    /**
     * Get all unmissable spots for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<UnmissableSpotResponse>>> getAllSpots() {
        List<UnmissableSpotResponse> spots = unmissableSpotService.getAllSpots();
        return ResponseEntity.ok(ApiResponse.ok("All unmissable spots retrieved successfully.", spots));
    }

    /**
     * Get spot by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UnmissableSpotResponse>> getSpotById(@PathVariable UUID id) {
        UnmissableSpotResponse response = unmissableSpotService.getSpotById(id);
        return ResponseEntity.ok(ApiResponse.ok("Unmissable spot retrieved successfully.", response));
    }

    /**
     * Create a new unmissable spot.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UnmissableSpotResponse>> createSpot(
            @Valid @RequestBody UnmissableSpotRequest request) {
        log.info("Admin creating unmissable spot: {}", request.getTitle());
        UnmissableSpotResponse response = unmissableSpotService.createSpot(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Unmissable spot created successfully.", response));
    }

    /**
     * Update an existing unmissable spot.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UnmissableSpotResponse>> updateSpot(
            @PathVariable UUID id,
            @Valid @RequestBody UnmissableSpotRequest request) {
        log.info("Admin updating unmissable spot ID {}: {}", id, request.getTitle());
        UnmissableSpotResponse response = unmissableSpotService.updateSpot(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Unmissable spot updated successfully.", response));
    }

    /**
     * Delete an unmissable spot.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteSpot(@PathVariable UUID id) {
        log.info("Admin deleting unmissable spot ID: {}", id);
        unmissableSpotService.deleteSpot(id);
        return ResponseEntity.ok(ApiResponse.ok("Unmissable spot deleted successfully.", null));
    }

    /**
     * Toggle active visibility of an unmissable spot.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<UnmissableSpotResponse>> toggleActive(@PathVariable UUID id) {
        UnmissableSpotResponse response = unmissableSpotService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Unmissable spot visibility toggled successfully.", response));
    }

    /**
     * Reorder unmissable spots.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderSpots(@RequestBody List<UUID> spotIds) {
        unmissableSpotService.reorderSpots(spotIds);
        return ResponseEntity.ok(ApiResponse.ok("Unmissable spots reordered successfully.", null));
    }
}
