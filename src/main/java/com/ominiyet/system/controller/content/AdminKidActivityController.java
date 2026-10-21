package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.KidActivityRequest;
import com.ominiyet.system.dto.response.content.KidActivityResponse;
import com.ominiyet.system.service.content.KidActivityService;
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
@RequestMapping("/api/v1/admin/for-kids")
@RequiredArgsConstructor
@Slf4j
public class AdminKidActivityController {

    private final KidActivityService kidActivityService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<KidActivityResponse>>> getAllActivities() {
        List<KidActivityResponse> activities = kidActivityService.getAllActivities();
        return ResponseEntity.ok(ApiResponse.ok("All kid activities retrieved successfully.", activities));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<KidActivityResponse>> getActivityById(@PathVariable UUID id) {
        KidActivityResponse response = kidActivityService.getActivityById(id);
        return ResponseEntity.ok(ApiResponse.ok("Kid activity retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<KidActivityResponse>> createActivity(
            @Valid @RequestBody KidActivityRequest request) {
        log.info("Admin creating kid activity: {}", request.getTitle());
        KidActivityResponse response = kidActivityService.createActivity(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Kid activity created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<KidActivityResponse>> updateActivity(
            @PathVariable UUID id,
            @Valid @RequestBody KidActivityRequest request) {
        log.info("Admin updating kid activity ID {}: {}", id, request.getTitle());
        KidActivityResponse response = kidActivityService.updateActivity(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Kid activity updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteActivity(@PathVariable UUID id) {
        log.info("Admin deleting kid activity ID: {}", id);
        kidActivityService.deleteActivity(id);
        return ResponseEntity.ok(ApiResponse.ok("Kid activity deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<KidActivityResponse>> toggleActive(@PathVariable UUID id) {
        KidActivityResponse response = kidActivityService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Kid activity status toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderActivities(@RequestBody List<UUID> ids) {
        kidActivityService.reorderActivities(ids);
        return ResponseEntity.ok(ApiResponse.ok("Kid activities reordered successfully.", null));
    }
}
