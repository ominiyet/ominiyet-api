package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.UnmissableSpotResponse;
import com.ominiyet.system.service.content.UnmissableSpotService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/unmissable-spots")
@RequiredArgsConstructor
public class PublicUnmissableSpotController {

    private final UnmissableSpotService unmissableSpotService;

    /**
     * Get all active unmissable spots for public client carousel.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UnmissableSpotResponse>>> getActiveSpots() {
        List<UnmissableSpotResponse> spots = unmissableSpotService.getActiveSpots();
        return ResponseEntity.ok(ApiResponse.ok("Active unmissable spots retrieved successfully.", spots));
    }
}
