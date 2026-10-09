package com.ominiyet.system.controller.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleBookingStatusRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleBookingResponse;
import com.ominiyet.system.service.vehicle.VehicleBookingService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/vehicle-bookings")
@RequiredArgsConstructor
@Slf4j
public class AdminVehicleBookingController {

    private final VehicleBookingService vehicleBookingService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<VehicleBookingResponse>>> getAllBookings(
            @RequestParam(required = false) String status) {
        List<VehicleBookingResponse> bookings = vehicleBookingService.getAllBookings(status);
        return ResponseEntity.ok(ApiResponse.ok("Vehicle bookings retrieved successfully.", bookings));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getBookingStats() {
        Map<String, Object> stats = vehicleBookingService.getBookingStats();
        return ResponseEntity.ok(ApiResponse.ok("Vehicle booking statistics retrieved.", stats));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<VehicleBookingResponse>> getBookingById(@PathVariable UUID id) {
        VehicleBookingResponse response = vehicleBookingService.getBookingById(id);
        return ResponseEntity.ok(ApiResponse.ok("Booking retrieved successfully.", response));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<VehicleBookingResponse>> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody VehicleBookingStatusRequest request) {
        log.info("Admin updating booking ID {} status to: {}", id, request.getStatus());
        VehicleBookingResponse response = vehicleBookingService.updateBookingStatus(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Booking status updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBooking(@PathVariable UUID id) {
        log.info("Admin deleting booking ID: {}", id);
        vehicleBookingService.deleteBooking(id);
        return ResponseEntity.ok(ApiResponse.ok("Vehicle booking deleted successfully.", null));
    }
}
