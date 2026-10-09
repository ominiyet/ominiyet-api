package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.DestinationRequest;
import com.ominiyet.system.dto.response.content.DestinationResponse;
import com.ominiyet.system.service.content.DestinationService;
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
@RequestMapping("/api/v1/admin/destinations")
@RequiredArgsConstructor
@Slf4j
public class AdminDestinationController {

    private final DestinationService destinationService;

    /**
     * Get all destinations (Active and Inactive) for Admin/Host console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<DestinationResponse>>> getAllDestinations() {
        List<DestinationResponse> destinations = destinationService.getAllDestinations();
        return ResponseEntity.ok(ApiResponse.ok("All destinations retrieved successfully.", destinations));
    }

    /**
     * Get destination by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<DestinationResponse>> getDestinationById(@PathVariable UUID id) {
        DestinationResponse response = destinationService.getDestinationById(id);
        return ResponseEntity.ok(ApiResponse.ok("Destination retrieved successfully.", response));
    }

    /**
     * Create a new destination.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<DestinationResponse>> createDestination(
            @Valid @RequestBody DestinationRequest request) {
        log.info("Admin creating destination: {}", request.getName());
        DestinationResponse response = destinationService.createDestination(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Destination created successfully.", response));
    }

    /**
     * Update an existing destination.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<DestinationResponse>> updateDestination(
            @PathVariable UUID id,
            @Valid @RequestBody DestinationRequest request) {
        log.info("Admin updating destination with ID {}: {}", id, request.getName());
        DestinationResponse response = destinationService.updateDestination(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Destination updated successfully.", response));
    }

    /**
     * Delete destination by ID.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteDestination(@PathVariable UUID id) {
        log.info("Admin deleting destination with ID: {}", id);
        destinationService.deleteDestination(id);
        return ResponseEntity.ok(ApiResponse.ok("Destination deleted successfully.", null));
    }

    /**
     * Toggle destination active status.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<DestinationResponse>> toggleActive(@PathVariable UUID id) {
        DestinationResponse response = destinationService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Destination is now " + (response.isActive() ? "Active" : "Inactive"),
                response
        ));
    }

    /**
     * Reorder destinations.
     */
    @PatchMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderDestinations(@RequestBody List<UUID> orderedIds) {
        destinationService.reorderDestinations(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Destinations reordered successfully.", null));
    }
}
