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
    public List<TourPackageResponse> getActivePackages() {
        return tourPackageRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .filter(this::isNotOneDayTour)
                .sorted(this::comparePackageDurationAsc)
                .map(TourPackageResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourPackageResponse> getOneDayPackages() {
        return tourPackageRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .filter(pkg -> !isNotOneDayTour(pkg))
                .map(TourPackageResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourPackageResponse> getPackagesByCategory(String category) {
        if (category == null || category.isBlank()) {
            return getActivePackages();
        }
        String cat = category.trim().toLowerCase();
        if ("1-day".equals(cat) || "1-day-tours".equals(cat) || "1-day-tour".equals(cat) || "1day".equals(cat) || "1day-tours".equals(cat)) {
            return getOneDayPackages();
        }
        return tourPackageRepository.findAllByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(cat)
                .stream()
                .filter(this::isNotOneDayTour)
                .sorted(this::comparePackageDurationAsc)
                .map(TourPackageResponse::fromEntity)
                .collect(Collectors.toList());
    }

    private boolean isNotOneDayTour(TourPackage pkg) {
        if (pkg == null) return false;
        String cat = pkg.getCategory() != null ? pkg.getCategory().toLowerCase().trim() : "";
        String catLabel = pkg.getCategoryLabel() != null ? pkg.getCategoryLabel().toLowerCase().trim() : "";
        String days = pkg.getDays() != null ? pkg.getDays().toLowerCase().trim() : "";

        // Multi-day ranges like 1 - 2 Days are NOT 1-day tours
        boolean hasRange = (cat + " " + catLabel + " " + days).matches(".*\\d+\\s*-\\s*\\d+.*");
        if (hasRange) {
            return true;
        }

        if ("1-day".equals(cat) || "1-day-tours".equals(cat) || "1-day-tour".equals(cat) || "1day".equals(cat) || "1day-tours".equals(cat)) {
            return false;
        }
        if ("1 day".equals(catLabel) || "1 day tour".equals(catLabel) || "1 day tours".equals(catLabel) || "1-day".equals(catLabel) || "1-day-tours".equals(catLabel)) {
            return false;
        }
        if (cat.matches("^1\\s*day(\\s*tours?)?$") || catLabel.matches("^1\\s*day(\\s*tours?)?$")) {
            return false;
        }
        if (days.matches("^1\\s*day.*") && !days.contains("night")) {
            return false;
        }
        if (days.contains("1 day") && !days.contains("night")) {
            return false;
        }

        return true;
    }

    private int extractDurationDays(TourPackage pkg) {
        if (pkg == null) return 999;
        String combined = ((pkg.getCategoryLabel() != null ? pkg.getCategoryLabel() : "") + " "
                + (pkg.getCategory() != null ? pkg.getCategory() : "") + " "
                + (pkg.getDays() != null ? pkg.getDays() : "")).toLowerCase();

        java.util.regex.Matcher rangeMatcher = java.util.regex.Pattern.compile("(\\d+)\\s*-\\s*(\\d+)[\\s-]*(?:days?|nights?)").matcher(combined);
        if (rangeMatcher.find()) {
            return Integer.parseInt(rangeMatcher.group(2));
        }

        java.util.regex.Matcher daysMatcher = java.util.regex.Pattern.compile("(\\d+)\\s*days?").matcher(combined);
        if (daysMatcher.find()) {
            return Integer.parseInt(daysMatcher.group(1));
        }

        java.util.regex.Matcher nightsMatcher = java.util.regex.Pattern.compile("(\\d+)\\s*nights?").matcher(combined);
        if (nightsMatcher.find()) {
            return Integer.parseInt(nightsMatcher.group(1)) + 1;
        }

        return 0;
    }

    private int comparePackageDurationAsc(TourPackage a, TourPackage b) {
        int daysA = extractDurationDays(a);
        int daysB = extractDurationDays(b);

        if (daysA > 0 && daysB > 0) {
            if (daysA != daysB) return Integer.compare(daysA, daysB);
            int orderA = a.getDisplayOrder() != null ? a.getDisplayOrder() : 999;
            int orderB = b.getDisplayOrder() != null ? b.getDisplayOrder() : 999;
            if (orderA != orderB) return Integer.compare(orderA, orderB);
            return a.getTitle().compareToIgnoreCase(b.getTitle());
        }

        if (daysA == 0 && daysB > 0) return -1;
        if (daysB == 0 && daysA > 0) return 1;

        int orderA = a.getDisplayOrder() != null ? a.getDisplayOrder() : 999;
        int orderB = b.getDisplayOrder() != null ? b.getDisplayOrder() : 999;
        if (orderA != orderB) return Integer.compare(orderA, orderB);
        return a.getTitle().compareToIgnoreCase(b.getTitle());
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
        String slug = generateSlug(request.getSlug(), request.getTitle());

        if (tourPackageRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Integer displayOrder = request.getDisplayOrder();
        if (displayOrder == null) {
            displayOrder = (int) (tourPackageRepository.count() + 1);
        }

        TourPackage pkg = TourPackage.builder()
                .slug(slug)
                .title(request.getTitle())
                .category(request.getCategory().toLowerCase())
                .categoryLabel(request.getCategoryLabel())
                .badgeText(request.getBadgeText())
                .badgeColor(request.getBadgeColor())
                .days(request.getDays())
                .pax(request.getPax())
                .vehicleType(request.getVehicleType())
                .price(request.getPrice())
                .pricePer(request.getPricePer())
                .imageUrl(request.getImageUrl())
                .galleryImages(request.getGalleryImages())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .route(request.getRoute())
                .overview(request.getOverview())
                .inclusions(request.getInclusions())
                .itinerary(request.getItinerary())
                .hotels(request.getHotels())
                .locationName(request.getLocationName())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .displayOrder(displayOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        TourPackage saved = tourPackageRepository.save(pkg);
        log.info("Created TourPackage '{}' with ID {}", saved.getTitle(), saved.getId());
        return TourPackageResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public TourPackageResponse updatePackage(UUID id, TourPackageRequest request) {
        TourPackage pkg = tourPackageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour package not found with ID: " + id));

        String slug = generateSlug(request.getSlug(), request.getTitle());
        if (tourPackageRepository.existsBySlugAndIdNot(slug, id)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        pkg.setSlug(slug);
        pkg.setTitle(request.getTitle());
        pkg.setCategory(request.getCategory().toLowerCase());
        pkg.setCategoryLabel(request.getCategoryLabel());
        pkg.setBadgeText(request.getBadgeText());
        pkg.setBadgeColor(request.getBadgeColor());
        pkg.setDays(request.getDays());
        pkg.setPax(request.getPax());
        pkg.setVehicleType(request.getVehicleType());
        pkg.setPrice(request.getPrice());
        pkg.setPricePer(request.getPricePer());
        pkg.setImageUrl(request.getImageUrl());
        pkg.setGalleryImages(request.getGalleryImages());
        pkg.setYoutubeVideoUrl(request.getYoutubeVideoUrl());
        pkg.setRoute(request.getRoute());
        pkg.setOverview(request.getOverview());
        pkg.setInclusions(request.getInclusions());
        pkg.setItinerary(request.getItinerary());
        pkg.setHotels(request.getHotels());
        pkg.setLocationName(request.getLocationName());
        pkg.setLatitude(request.getLatitude());
        pkg.setLongitude(request.getLongitude());

        if (request.getDisplayOrder() != null) {
            pkg.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            pkg.setActive(request.getIsActive());
        }

        TourPackage updated = tourPackageRepository.save(pkg);
        log.info("Updated TourPackage '{}' with ID {}", updated.getTitle(), updated.getId());
        return TourPackageResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deletePackage(UUID id) {
        if (!tourPackageRepository.existsById(id)) {
            throw new NotFoundException("Tour package not found with ID: " + id);
        }
        tourPackageRepository.deleteById(id);
        log.info("Deleted TourPackage with ID {}", id);
    }

    @Override
    @Transactional
    public TourPackageResponse toggleActive(UUID id) {
        TourPackage pkg = tourPackageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour package not found with ID: " + id));
        pkg.setActive(!pkg.isActive());
        TourPackage saved = tourPackageRepository.save(pkg);
        log.info("Toggled TourPackage '{}' active status to {}", saved.getTitle(), saved.isActive());
        return TourPackageResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderPackages(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int order = i + 1;
            tourPackageRepository.findById(id).ifPresent(pkg -> {
                pkg.setDisplayOrder(order);
                tourPackageRepository.save(pkg);
            });
        }
        log.info("Reordered {} tour packages", orderedIds.size());
    }

    private String generateSlug(String userSlug, String title) {
        String base = (userSlug != null && !userSlug.isBlank()) ? userSlug : title;
        if (base == null || base.isBlank()) {
            return "package-" + UUID.randomUUID().toString().substring(0, 8);
        }
        return base.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-");
    }
}
