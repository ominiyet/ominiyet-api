package com.ominiyet.system.controller.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleBookingRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleBookingResponse;
import com.ominiyet.system.service.vehicle.VehicleBookingService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/public/vehicle-bookings")
@RequiredArgsConstructor
@Slf4j
public class PublicVehicleBookingController {

    private final VehicleBookingService vehicleBookingService;

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleBookingResponse>> submitBooking(
            @Valid @RequestBody VehicleBookingRequest request) {
        log.info("Public vehicle booking inquiry received from: {} for vehicle/transfer: {}",
                request.getFullName(), request.getVehicleName());
        VehicleBookingResponse response = vehicleBookingService.createPublicBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Vehicle booking request submitted successfully. Ref: " + response.getBookingRef(), response));
    }

    @GetMapping("/ref/{bookingRef}")
    public ResponseEntity<ApiResponse<VehicleBookingResponse>> getBookingByRef(
            @PathVariable String bookingRef) {
        VehicleBookingResponse response = vehicleBookingService.getBookingByRef(bookingRef);
        return ResponseEntity.ok(ApiResponse.ok("Booking details retrieved.", response));
    }
}
