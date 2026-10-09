package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.DestinationRequest;
import com.ominiyet.system.dto.response.content.DestinationResponse;

import java.util.List;
import java.util.UUID;

public interface DestinationService {

    List<DestinationResponse> getActiveDestinations();

    List<DestinationResponse> getAllDestinations();

    DestinationResponse getDestinationById(UUID id);

    DestinationResponse getDestinationBySlug(String slug);

    DestinationResponse createDestination(DestinationRequest request);

    DestinationResponse updateDestination(UUID id, DestinationRequest request);

    void deleteDestination(UUID id);

    DestinationResponse toggleActive(UUID id);

    void reorderDestinations(List<UUID> orderedIds);
}
