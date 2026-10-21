package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.IslandEventRequest;
import com.ominiyet.system.dto.response.content.IslandEventResponse;

import java.util.List;
import java.util.UUID;

public interface IslandEventService {

    List<IslandEventResponse> getActiveEvents();

    List<IslandEventResponse> getAllEvents();

    IslandEventResponse getEventById(UUID id);

    IslandEventResponse getEventBySlug(String slug);

    IslandEventResponse createEvent(IslandEventRequest request);

    IslandEventResponse updateEvent(UUID id, IslandEventRequest request);

    void deleteEvent(UUID id);

    IslandEventResponse toggleActive(UUID id);

    void reorderEvents(List<UUID> ids);

    List<IslandEventResponse> syncSriLankaCalendar(int year);
}
