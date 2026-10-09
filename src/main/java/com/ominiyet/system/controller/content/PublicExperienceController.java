package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.ExperienceResponse;
import com.ominiyet.system.service.content.ExperienceService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/experiences")
@RequiredArgsConstructor
public class PublicExperienceController {

    private final ExperienceService experienceService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ExperienceResponse>>> getActiveExperiences() {
        List<ExperienceResponse> experiences = experienceService.getActiveExperiences();
        return ResponseEntity.ok(ApiResponse.ok("Active experiences retrieved successfully.", experiences));
    }

    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<ExperienceResponse>> getExperience(@PathVariable String idOrSlug) {
        ExperienceResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = experienceService.getExperienceById(id);
        } catch (IllegalArgumentException e) {
            response = experienceService.getExperienceBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Experience retrieved successfully.", response));
    }
}
