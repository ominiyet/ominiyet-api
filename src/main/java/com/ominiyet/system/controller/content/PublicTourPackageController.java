package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.TourPackageResponse;
import com.ominiyet.system.service.content.TourPackageService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/packages")
@RequiredArgsConstructor
public class PublicTourPackageController {

    private final TourPackageService tourPackageService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TourPackageResponse>>> getActivePackages(
            @RequestParam(required = false) String category) {
        List<TourPackageResponse> packages = tourPackageService.getActivePackages(category);
        return ResponseEntity.ok(ApiResponse.ok("Active tour packages retrieved successfully.", packages));
    }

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
