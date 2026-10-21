package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.KidActivityResponse;
import com.ominiyet.system.service.content.KidActivityService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/for-kids")
@RequiredArgsConstructor
@Slf4j
public class PublicKidActivityController {

    private final KidActivityService kidActivityService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<KidActivityResponse>>> getActiveActivities() {
        List<KidActivityResponse> activities = kidActivityService.getPublicActiveActivities();
        return ResponseEntity.ok(ApiResponse.ok("Active kid activities retrieved successfully.", activities));
    }

    @GetMapping("/{slugOrId}")
    public ResponseEntity<ApiResponse<KidActivityResponse>> getActivityBySlug(@PathVariable String slugOrId) {
        KidActivityResponse response = kidActivityService.getActivityBySlug(slugOrId);
        return ResponseEntity.ok(ApiResponse.ok("Kid activity retrieved successfully.", response));
    }
}
