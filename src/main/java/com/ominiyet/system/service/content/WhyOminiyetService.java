package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.WhyOminiyetFeatureRequest;
import com.ominiyet.system.dto.request.content.WhyOminiyetSectionRequest;
import com.ominiyet.system.dto.response.content.WhyOminiyetFeatureResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetSectionResponse;

import java.util.List;
import java.util.UUID;

public interface WhyOminiyetService {

    WhyOminiyetResponse getPublicData();

    WhyOminiyetResponse getAdminData();

    WhyOminiyetSectionResponse updateSection(WhyOminiyetSectionRequest request);

    WhyOminiyetFeatureResponse createFeature(WhyOminiyetFeatureRequest request);

    WhyOminiyetFeatureResponse updateFeature(UUID id, WhyOminiyetFeatureRequest request);

    void deleteFeature(UUID id);

    WhyOminiyetFeatureResponse toggleFeatureActive(UUID id);

    void reorderFeatures(List<UUID> orderedIds);
}
