package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.TourPackageRequest;
import com.ominiyet.system.dto.response.content.TourPackageResponse;

import java.util.List;
import java.util.UUID;

public interface TourPackageService {

    List<TourPackageResponse> getActivePackages();

    List<TourPackageResponse> getOneDayPackages();

    List<TourPackageResponse> getPackagesByCategory(String category);

    List<TourPackageResponse> getAllPackages();

    TourPackageResponse getPackageById(UUID id);

    TourPackageResponse getPackageBySlug(String slug);

    TourPackageResponse createPackage(TourPackageRequest request);

    TourPackageResponse updatePackage(UUID id, TourPackageRequest request);

    void deletePackage(UUID id);

    TourPackageResponse toggleActive(UUID id);

    void reorderPackages(List<UUID> orderedIds);
}
