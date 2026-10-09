package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.HeroSlideRequest;
import com.ominiyet.system.dto.response.content.HeroSlideResponse;

import java.util.List;
import java.util.UUID;

public interface HeroSlideService {

    List<HeroSlideResponse> getActiveSlides();

    List<HeroSlideResponse> getAllSlides();

    HeroSlideResponse getSlideById(UUID id);

    HeroSlideResponse createSlide(HeroSlideRequest request);

    HeroSlideResponse updateSlide(UUID id, HeroSlideRequest request);

    void deleteSlide(UUID id);

    HeroSlideResponse toggleActive(UUID id);

    void reorderSlides(List<UUID> orderedIds);
}
