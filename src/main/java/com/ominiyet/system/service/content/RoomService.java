package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.RoomRequest;
import com.ominiyet.system.dto.response.content.RoomResponse;

import java.util.List;
import java.util.UUID;

public interface RoomService {

    List<RoomResponse> getActiveRooms();

    List<RoomResponse> getAllRooms();

    RoomResponse getRoomById(UUID id);

    RoomResponse getRoomBySlug(String slug);

    RoomResponse createRoom(RoomRequest request);

    RoomResponse updateRoom(UUID id, RoomRequest request);

    void deleteRoom(UUID id);

    RoomResponse toggleActive(UUID id);

    void reorderRooms(List<UUID> orderedIds);
}
