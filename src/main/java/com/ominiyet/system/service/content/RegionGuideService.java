package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.RegionGuideRequest;
import com.ominiyet.system.dto.response.content.RegionGuideResponse;

import java.util.List;
import java.util.UUID;

public interface RegionGuideService {

    List<RegionGuideResponse> getActiveRegionGuides();

    List<RegionGuideResponse> getAllRegionGuides();

    RegionGuideResponse getRegionGuideById(UUID id);

    RegionGuideResponse getRegionGuideBySlug(String slug);

    RegionGuideResponse createRegionGuide(RegionGuideRequest request);

    RegionGuideResponse updateRegionGuide(UUID id, RegionGuideRequest request);

    void deleteRegionGuide(UUID id);

    RegionGuideResponse toggleActive(UUID id);

    void reorderRegionGuides(List<UUID> orderedIds);
}
