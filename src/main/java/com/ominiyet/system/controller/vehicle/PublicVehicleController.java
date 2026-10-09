package com.ominiyet.system.controller.vehicle;

import com.ominiyet.system.dto.response.vehicle.VehicleResponse;
import com.ominiyet.system.service.vehicle.VehicleService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/vehicles")
@RequiredArgsConstructor
@Slf4j
public class PublicVehicleController {

    private final VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<VehicleResponse>>> getActiveVehicles() {
        List<VehicleResponse> vehicles = vehicleService.getPublicActiveVehicles();
        return ResponseEntity.ok(ApiResponse.ok("Active chauffeur vehicles retrieved successfully.", vehicles));
    }

    @GetMapping("/{slug}")
    public ResponseEntity<ApiResponse<VehicleResponse>> getVehicleBySlug(@PathVariable String slug) {
        VehicleResponse response = vehicleService.getVehicleBySlug(slug);
        return ResponseEntity.ok(ApiResponse.ok("Vehicle retrieved successfully.", response));
    }
}
