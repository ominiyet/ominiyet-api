package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.KidActivityRequest;
import com.ominiyet.system.dto.response.content.KidActivityResponse;

import java.util.List;
import java.util.UUID;

public interface KidActivityService {

    List<KidActivityResponse> getPublicActiveActivities();

    List<KidActivityResponse> getAllActivities();

    KidActivityResponse getActivityById(UUID id);

    KidActivityResponse getActivityBySlug(String slugOrId);

    KidActivityResponse createActivity(KidActivityRequest request);

    KidActivityResponse updateActivity(UUID id, KidActivityRequest request);

    void deleteActivity(UUID id);

    KidActivityResponse toggleActive(UUID id);

    void reorderActivities(List<UUID> orderedIds);
}
