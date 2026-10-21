package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.IslandEventRequest;
import com.ominiyet.system.dto.response.content.IslandEventResponse;
import com.ominiyet.system.service.content.IslandEventService;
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
@RequestMapping("/api/v1/admin/events")
@RequiredArgsConstructor
@Slf4j
public class AdminIslandEventController {

    private final IslandEventService islandEventService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<IslandEventResponse>>> getAllEvents() {
        List<IslandEventResponse> events = islandEventService.getAllEvents();
        return ResponseEntity.ok(ApiResponse.ok("All events retrieved successfully.", events));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<IslandEventResponse>> getEventById(@PathVariable UUID id) {
        IslandEventResponse response = islandEventService.getEventById(id);
        return ResponseEntity.ok(ApiResponse.ok("Event retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<IslandEventResponse>> createEvent(
            @Valid @RequestBody IslandEventRequest request) {
        log.info("Admin creating event: {}", request.getTitle());
        IslandEventResponse response = islandEventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Event created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<IslandEventResponse>> updateEvent(
            @PathVariable UUID id,
            @Valid @RequestBody IslandEventRequest request) {
        log.info("Admin updating event ID {}: {}", id, request.getTitle());
        IslandEventResponse response = islandEventService.updateEvent(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Event updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteEvent(@PathVariable UUID id) {
        log.info("Admin deleting event ID: {}", id);
        islandEventService.deleteEvent(id);
        return ResponseEntity.ok(ApiResponse.ok("Event deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<IslandEventResponse>> toggleActive(@PathVariable UUID id) {
        IslandEventResponse response = islandEventService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Event visibility toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderEvents(@RequestBody List<UUID> ids) {
        islandEventService.reorderEvents(ids);
        return ResponseEntity.ok(ApiResponse.ok("Events reordered successfully.", null));
    }

    @PostMapping("/sync-sri-lanka-calendar")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<IslandEventResponse>>> syncSriLankaCalendar(
            @RequestParam(defaultValue = "2026") int year) {
        log.info("Admin syncing Sri Lanka Calendar for year: {}", year);
        List<IslandEventResponse> events = islandEventService.syncSriLankaCalendar(year);
        return ResponseEntity.ok(ApiResponse.ok("Sri Lanka Calendar synced successfully.", events));
    }
}
