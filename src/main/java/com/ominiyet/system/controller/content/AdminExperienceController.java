package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.ExperienceRequest;
import com.ominiyet.system.dto.response.content.ExperienceResponse;
import com.ominiyet.system.service.content.ExperienceService;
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
@RequestMapping("/api/v1/admin/experiences")
@RequiredArgsConstructor
@Slf4j
public class AdminExperienceController {

    private final ExperienceService experienceService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<ExperienceResponse>>> getAllExperiences() {
        List<ExperienceResponse> experiences = experienceService.getAllExperiences();
        return ResponseEntity.ok(ApiResponse.ok("All experiences retrieved successfully.", experiences));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ExperienceResponse>> getExperienceById(@PathVariable UUID id) {
        ExperienceResponse response = experienceService.getExperienceById(id);
        return ResponseEntity.ok(ApiResponse.ok("Experience retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ExperienceResponse>> createExperience(
            @Valid @RequestBody ExperienceRequest request) {
        log.info("Admin creating experience: {}", request.getTitle());
        ExperienceResponse response = experienceService.createExperience(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Experience created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ExperienceResponse>> updateExperience(
            @PathVariable UUID id,
            @Valid @RequestBody ExperienceRequest request) {
        log.info("Admin updating experience ID {}: {}", id, request.getTitle());
        ExperienceResponse response = experienceService.updateExperience(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Experience updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteExperience(@PathVariable UUID id) {
        log.info("Admin deleting experience ID: {}", id);
        experienceService.deleteExperience(id);
        return ResponseEntity.ok(ApiResponse.ok("Experience deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ExperienceResponse>> toggleActive(@PathVariable UUID id) {
        ExperienceResponse response = experienceService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Experience visibility toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderExperiences(@RequestBody List<UUID> ids) {
        experienceService.reorderExperiences(ids);
        return ResponseEntity.ok(ApiResponse.ok("Experiences reordered successfully.", null));
    }
}
