package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.RoomRequest;
import com.ominiyet.system.dto.response.content.RoomResponse;
import com.ominiyet.system.service.content.RoomService;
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
@RequestMapping("/api/v1/admin/rooms")
@RequiredArgsConstructor
@Slf4j
public class AdminRoomController {

    private final RoomService roomService;

    /**
     * Get all rooms for admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getAllRooms() {
        List<RoomResponse> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(ApiResponse.ok("All rooms retrieved successfully.", rooms));
    }

    /**
     * Get room by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomById(@PathVariable UUID id) {
        RoomResponse response = roomService.getRoomById(id);
        return ResponseEntity.ok(ApiResponse.ok("Room retrieved successfully.", response));
    }

    /**
     * Create a new room.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomResponse>> createRoom(
            @Valid @RequestBody RoomRequest request) {
        log.info("Admin creating room: {}", request.getTitle());
        RoomResponse response = roomService.createRoom(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Room created successfully.", response));
    }

    /**
     * Update an existing room.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomResponse>> updateRoom(
            @PathVariable UUID id,
            @Valid @RequestBody RoomRequest request) {
        log.info("Admin updating room ID: {}", id);
        RoomResponse response = roomService.updateRoom(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Room updated successfully.", response));
    }

    /**
     * Delete a room.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteRoom(@PathVariable UUID id) {
        log.info("Admin deleting room ID: {}", id);
        roomService.deleteRoom(id);
        return ResponseEntity.ok(ApiResponse.ok("Room deleted successfully.", null));
    }

    /**
     * Toggle active status.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<RoomResponse>> toggleActive(@PathVariable UUID id) {
        RoomResponse response = roomService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Room status updated successfully.", response));
    }

    /**
     * Reorder rooms.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderRooms(@RequestBody List<UUID> orderedIds) {
        roomService.reorderRooms(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Rooms reordered successfully.", null));
    }
}
