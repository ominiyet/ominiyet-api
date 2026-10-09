package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.TourPackageRequest;
import com.ominiyet.system.dto.response.content.TourPackageResponse;
import com.ominiyet.system.entity.content.TourPackage;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.TourPackageRepository;
import com.ominiyet.system.service.content.TourPackageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TourPackageServiceImpl implements TourPackageService {

    private final TourPackageRepository tourPackageRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TourPackageResponse> getActivePackages(String category) {
        List<TourPackage> packages;
        if (category != null && !category.isBlank() && !"all".equalsIgnoreCase(category)) {
            packages = tourPackageRepository.findAllByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(category.toLowerCase());
        } else {
            packages = tourPackageRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc();
        }
        return packages.stream().map(TourPackageResponse::fromEntity).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourPackageResponse> getAllPackages() {
        return tourPackageRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(TourPackageResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TourPackageResponse getPackageById(UUID id) {
        TourPackage pkg = tourPackageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour package not found with ID: " + id));
        return TourPackageResponse.fromEntity(pkg);
    }

    @Override
    @Transactional(readOnly = true)
    public TourPackageResponse getPackageBySlug(String slug) {
        TourPackage pkg = tourPackageRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Tour package not found with slug: " + slug));
        return TourPackageResponse.fromEntity(pkg);
    }

    @Override
    @Transactional
    public TourPackageResponse createPackage(TourPackageRequest request) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getTitle().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<TourPackage> all = tourPackageRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        TourPackage pkg = TourPackage.builder()
                .slug(slug)
                .title(request.getTitle().trim())
                .category(request.getCategory().toLowerCase().trim())
                .badgeText(request.getBadgeText())
                .badgeColor(request.getBadgeColor() != null ? request.getBadgeColor() : "amber")
                .imageUrl(request.getImageUrl().trim())
                .galleryImages(request.getGalleryImages())
                .meta(request.getMeta().trim())
                .inclusions(request.getInclusions().trim())
                .description(request.getDescription())
                .price(request.getPrice().trim())
                .pricePer(request.getPricePer().trim())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .itineraryDetails(request.getItineraryDetails())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        pkg = tourPackageRepository.save(pkg);
        log.info("Created TourPackage: {} (ID: {})", pkg.getTitle(), pkg.getId());
        return TourPackageResponse.fromEntity(pkg);
    }

    @Override
    @Transactional
    public TourPackageResponse updatePackage(UUID id, TourPackageRequest request) {
        TourPackage pkg = tourPackageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour package not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            pkg.setSlug(request.getSlug().trim());
        }
        pkg.setTitle(request.getTitle().trim());
        pkg.setCategory(request.getCategory().toLowerCase().trim());
        pkg.setBadgeText(request.getBadgeText());
        pkg.setBadgeColor(request.getBadgeColor());
        pkg.setImageUrl(request.getImageUrl().trim());
        pkg.setGalleryImages(request.getGalleryImages());
        pkg.setMeta(request.getMeta().trim());
        pkg.setInclusions(request.getInclusions().trim());
        pkg.setDescription(request.getDescription());
        pkg.setPrice(request.getPrice().trim());
        pkg.setPricePer(request.getPricePer().trim());
        pkg.setYoutubeVideoUrl(request.getYoutubeVideoUrl());
        pkg.setItineraryDetails(request.getItineraryDetails());

        if (request.getDisplayOrder() != null) {
            pkg.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            pkg.setActive(request.getIsActive());
        }

        pkg = tourPackageRepository.save(pkg);
        log.info("Updated TourPackage: {} (ID: {})", pkg.getTitle(), pkg.getId());
        return TourPackageResponse.fromEntity(pkg);
    }

    @Override
    @Transactional
    public void deletePackage(UUID id) {
        if (!tourPackageRepository.existsById(id)) {
            throw new NotFoundException("Tour package not found with ID: " + id);
        }
        tourPackageRepository.deleteById(id);
        log.info("Deleted TourPackage with ID: {}", id);
    }

    @Override
    @Transactional
    public TourPackageResponse toggleActive(UUID id) {
        TourPackage pkg = tourPackageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour package not found with ID: " + id));
        pkg.setActive(!pkg.isActive());
        pkg = tourPackageRepository.save(pkg);
        log.info("Toggled TourPackage visibility: {} to {}", pkg.getTitle(), pkg.isActive());
        return TourPackageResponse.fromEntity(pkg);
    }

    @Override
    @Transactional
    public void reorderPackages(List<UUID> ids) {
        for (int i = 0; i < ids.size(); i++) {
            UUID id = ids.get(i);
            int order = i + 1;
            tourPackageRepository.findById(id).ifPresent(p -> {
                p.setDisplayOrder(order);
                tourPackageRepository.save(p);
            });
        }
        log.info("Reordered {} tour packages", ids.size());
    }
}
