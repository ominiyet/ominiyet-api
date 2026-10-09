package com.ominiyet.system.controller.vehicle;

import com.ominiyet.system.dto.response.vehicle.AirportTransferResponse;
import com.ominiyet.system.service.vehicle.AirportTransferService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/airport-transfers")
@RequiredArgsConstructor
@Slf4j
public class PublicAirportTransferController {

    private final AirportTransferService airportTransferService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AirportTransferResponse>>> getActiveAirportTransfers() {
        List<AirportTransferResponse> list = airportTransferService.getPublicActiveTransfers();
        return ResponseEntity.ok(ApiResponse.ok("Airport transfer rates retrieved successfully.", list));
    }
}
