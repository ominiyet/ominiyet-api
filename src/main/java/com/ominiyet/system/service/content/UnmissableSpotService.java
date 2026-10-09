package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.UnmissableSpotRequest;
import com.ominiyet.system.dto.response.content.UnmissableSpotResponse;

import java.util.List;
import java.util.UUID;

public interface UnmissableSpotService {

    List<UnmissableSpotResponse> getActiveSpots();

    List<UnmissableSpotResponse> getAllSpots();

    UnmissableSpotResponse getSpotById(UUID id);

    UnmissableSpotResponse createSpot(UnmissableSpotRequest request);

    UnmissableSpotResponse updateSpot(UUID id, UnmissableSpotRequest request);

    void deleteSpot(UUID id);

    UnmissableSpotResponse toggleActive(UUID id);

    void reorderSpots(List<UUID> spotIds);
}
