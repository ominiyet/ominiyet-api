package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.RoomResponse;
import com.ominiyet.system.service.content.RoomService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/rooms")
@RequiredArgsConstructor
@Slf4j
public class PublicRoomController {

    private final RoomService roomService;

    /**
     * Get all active rooms for public website.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getActiveRooms() {
        List<RoomResponse> rooms = roomService.getActiveRooms();
        return ResponseEntity.ok(ApiResponse.ok("Active rooms retrieved successfully.", rooms));
    }

    /**
     * Get room by slug or UUID.
     */
    @GetMapping("/{slugOrId}")
    public ResponseEntity<ApiResponse<RoomResponse>> getRoomBySlugOrId(@PathVariable String slugOrId) {
        RoomResponse response;
        try {
            UUID id = UUID.fromString(slugOrId);
            response = roomService.getRoomById(id);
        } catch (IllegalArgumentException e) {
            response = roomService.getRoomBySlug(slugOrId);
        }
        return ResponseEntity.ok(ApiResponse.ok("Room retrieved successfully.", response));
    }
}
