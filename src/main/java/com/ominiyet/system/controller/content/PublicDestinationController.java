package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.DestinationResponse;
import com.ominiyet.system.service.content.DestinationService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/destinations")
@RequiredArgsConstructor
@Slf4j
public class PublicDestinationController {

    private final DestinationService destinationService;

    /**
     * Get all active destinations sorted by display order.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DestinationResponse>>> getActiveDestinations() {
        List<DestinationResponse> destinations = destinationService.getActiveDestinations();
        return ResponseEntity.ok(ApiResponse.ok("Active destinations retrieved successfully.", destinations));
    }

    /**
     * Get destination by ID or slug (e.g. /api/v1/public/destinations/sigiriya).
     */
    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<DestinationResponse>> getDestination(@PathVariable String idOrSlug) {
        DestinationResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = destinationService.getDestinationById(id);
        } catch (IllegalArgumentException e) {
            response = destinationService.getDestinationBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Destination retrieved successfully.", response));
    }
}
