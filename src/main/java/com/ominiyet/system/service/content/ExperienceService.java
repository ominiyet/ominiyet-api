package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.ExperienceRequest;
import com.ominiyet.system.dto.response.content.ExperienceResponse;

import java.util.List;
import java.util.UUID;

public interface ExperienceService {

    List<ExperienceResponse> getActiveExperiences();

    List<ExperienceResponse> getAllExperiences();

    ExperienceResponse getExperienceById(UUID id);

    ExperienceResponse getExperienceBySlug(String slug);

    ExperienceResponse createExperience(ExperienceRequest request);

    ExperienceResponse updateExperience(UUID id, ExperienceRequest request);

    void deleteExperience(UUID id);

    ExperienceResponse toggleActive(UUID id);

    void reorderExperiences(List<UUID> ids);
}
