package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.IslandEventResponse;
import com.ominiyet.system.service.content.IslandEventService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/events")
@RequiredArgsConstructor
public class PublicIslandEventController {

    private final IslandEventService islandEventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<IslandEventResponse>>> getActiveEvents() {
        List<IslandEventResponse> events = islandEventService.getActiveEvents();
        return ResponseEntity.ok(ApiResponse.ok("Active events retrieved successfully.", events));
    }

    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<IslandEventResponse>> getEvent(@PathVariable String idOrSlug) {
        IslandEventResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = islandEventService.getEventById(id);
        } catch (IllegalArgumentException e) {
            response = islandEventService.getEventBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Event retrieved successfully.", response));
    }
}
