package com.ominiyet.system.controller.vehicle;

import com.ominiyet.system.dto.request.vehicle.AirportTransferRequest;
import com.ominiyet.system.dto.response.vehicle.AirportTransferResponse;
import com.ominiyet.system.service.vehicle.AirportTransferService;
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
@RequestMapping("/api/v1/admin/airport-transfers")
@RequiredArgsConstructor
@Slf4j
public class AdminAirportTransferController {

    private final AirportTransferService airportTransferService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<AirportTransferResponse>>> getAllTransfers() {
        List<AirportTransferResponse> list = airportTransferService.getAllTransfers();
        return ResponseEntity.ok(ApiResponse.ok("All airport transfers retrieved successfully.", list));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<AirportTransferResponse>> getTransferById(@PathVariable UUID id) {
        AirportTransferResponse response = airportTransferService.getTransferById(id);
        return ResponseEntity.ok(ApiResponse.ok("Airport transfer retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<AirportTransferResponse>> createTransfer(
            @Valid @RequestBody AirportTransferRequest request) {
        log.info("Admin creating airport transfer to: {}", request.getDestination());
        AirportTransferResponse response = airportTransferService.createTransfer(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Airport transfer created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<AirportTransferResponse>> updateTransfer(
            @PathVariable UUID id,
            @Valid @RequestBody AirportTransferRequest request) {
        log.info("Admin updating airport transfer ID {}: {}", id, request.getDestination());
        AirportTransferResponse response = airportTransferService.updateTransfer(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Airport transfer updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteTransfer(@PathVariable UUID id) {
        log.info("Admin deleting airport transfer ID: {}", id);
        airportTransferService.deleteTransfer(id);
        return ResponseEntity.ok(ApiResponse.ok("Airport transfer deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<AirportTransferResponse>> toggleActive(@PathVariable UUID id) {
        AirportTransferResponse response = airportTransferService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Airport transfer status toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderTransfers(@RequestBody List<UUID> ids) {
        airportTransferService.reorderTransfers(ids);
        return ResponseEntity.ok(ApiResponse.ok("Airport transfers reordered successfully.", null));
    }
}
