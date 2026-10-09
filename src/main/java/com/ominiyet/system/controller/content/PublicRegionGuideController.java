package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.RegionGuideResponse;
import com.ominiyet.system.service.content.RegionGuideService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/region-guides")
@RequiredArgsConstructor
public class PublicRegionGuideController {

    private final RegionGuideService regionGuideService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RegionGuideResponse>>> getActiveRegionGuides() {
        List<RegionGuideResponse> regions = regionGuideService.getActiveRegionGuides();
        return ResponseEntity.ok(ApiResponse.ok("Active region guides retrieved successfully.", regions));
    }

    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<RegionGuideResponse>> getRegionGuide(@PathVariable String idOrSlug) {
        RegionGuideResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = regionGuideService.getRegionGuideById(id);
        } catch (IllegalArgumentException e) {
            response = regionGuideService.getRegionGuideBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Region guide retrieved successfully.", response));
    }
}
