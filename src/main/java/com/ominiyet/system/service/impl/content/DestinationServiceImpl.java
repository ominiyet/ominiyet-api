package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.DestinationRequest;
import com.ominiyet.system.dto.response.content.DestinationResponse;
import com.ominiyet.system.entity.content.Destination;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.DestinationRepository;
import com.ominiyet.system.service.content.DestinationService;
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
public class DestinationServiceImpl implements DestinationService {

    private final DestinationRepository destinationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DestinationResponse> getActiveDestinations() {
        return destinationRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(DestinationResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DestinationResponse> getAllDestinations() {
        return destinationRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(DestinationResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DestinationResponse getDestinationById(UUID id) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Destination not found with ID: " + id));
        return DestinationResponse.fromEntity(destination);
    }

    @Override
    @Transactional(readOnly = true)
    public DestinationResponse getDestinationBySlug(String slug) {
        Destination destination = destinationRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Destination not found with slug: " + slug));
        return DestinationResponse.fromEntity(destination);
    }

    @Override
    @Transactional
    public DestinationResponse createDestination(DestinationRequest request) {
        String slug = generateUniqueSlug(request.getSlug(), request.getName(), null);

        int order = (request.getDisplayOrder() != null && request.getDisplayOrder() > 0)
                ? request.getDisplayOrder()
                : (int) (destinationRepository.count() + 1);

        Destination destination = Destination.builder()
                .slug(slug)
                .name(request.getName().trim())
                .region(request.getRegion().trim().toLowerCase())
                .regionLabel(resolveRegionLabel(request.getRegion(), request.getRegionLabel()))
                .tag(request.getTag().trim())
                .sub(request.getSub().trim())
                .badgeText(request.getBadgeText())
                .badgeIcon(request.getBadgeIcon())
                .imageUrl(request.getImageUrl().trim())
                .galleryImages(request.getGalleryImages())
                .youtubeVideoUrl(cleanYoutubeUrl(request.getYoutubeVideoUrl()))
                .isLarge(Boolean.TRUE.equals(request.getIsLarge()))
                .overview(request.getOverview())
                .bestMonths(request.getBestMonths())
                .recommendedDuration(request.getRecommendedDuration())
                .distanceFromVilla(request.getDistanceFromVilla())
                .ticketInfo(request.getTicketInfo())
                .dressCode(request.getDressCode())
                .packingTips(request.getPackingTips())
                .highlights(request.getHighlights())
                .villaExperience(request.getVillaExperience())
                .locationName(request.getLocationName())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .displayOrder(order)
                .isActive(request.getIsActive() == null || request.getIsActive())
                .build();

        Destination saved = destinationRepository.save(destination);
        log.info("Created new destination: {} (slug: {})", saved.getName(), saved.getSlug());
        return DestinationResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public DestinationResponse updateDestination(UUID id, DestinationRequest request) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Destination not found with ID: " + id));

        String slug = generateUniqueSlug(request.getSlug(), request.getName(), id);

        destination.setSlug(slug);
        destination.setName(request.getName().trim());
        destination.setRegion(request.getRegion().trim().toLowerCase());
        destination.setRegionLabel(resolveRegionLabel(request.getRegion(), request.getRegionLabel()));
        destination.setTag(request.getTag().trim());
        destination.setSub(request.getSub().trim());
        destination.setBadgeText(request.getBadgeText());
        destination.setBadgeIcon(request.getBadgeIcon());
        destination.setImageUrl(request.getImageUrl().trim());
        destination.setGalleryImages(request.getGalleryImages());
        destination.setYoutubeVideoUrl(cleanYoutubeUrl(request.getYoutubeVideoUrl()));
        if (request.getIsLarge() != null) {
            destination.setLarge(request.getIsLarge());
        }
        destination.setOverview(request.getOverview());
        destination.setBestMonths(request.getBestMonths());
        destination.setRecommendedDuration(request.getRecommendedDuration());
        destination.setDistanceFromVilla(request.getDistanceFromVilla());
        destination.setTicketInfo(request.getTicketInfo());
        destination.setDressCode(request.getDressCode());
        destination.setPackingTips(request.getPackingTips());
        destination.setHighlights(request.getHighlights());
        destination.setVillaExperience(request.getVillaExperience());
        destination.setLocationName(request.getLocationName());
        destination.setLatitude(request.getLatitude());
        destination.setLongitude(request.getLongitude());

        if (request.getDisplayOrder() != null) {
            destination.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            destination.setActive(request.getIsActive());
        }

        Destination saved = destinationRepository.save(destination);
        log.info("Updated destination: {} (slug: {})", saved.getName(), saved.getSlug());
        return DestinationResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void deleteDestination(UUID id) {
        if (!destinationRepository.existsById(id)) {
            throw new NotFoundException("Destination not found with ID: " + id);
        }
        destinationRepository.deleteById(id);
        log.info("Deleted destination with ID: {}", id);
    }

    @Override
    @Transactional
    public DestinationResponse toggleActive(UUID id) {
        Destination destination = destinationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Destination not found with ID: " + id));
        destination.setActive(!destination.isActive());
        Destination saved = destinationRepository.save(destination);
        log.info("Toggled active status for destination: {} -> {}", saved.getName(), saved.isActive());
        return DestinationResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderDestinations(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            destinationRepository.findById(id).ifPresent(dest -> {
                dest.setDisplayOrder(newOrder);
                destinationRepository.save(dest);
            });
        }
        log.info("Reordered {} destinations", orderedIds.size());
    }

    private String generateUniqueSlug(String userSlug, String name, UUID currentId) {
        String base = (userSlug != null && !userSlug.isBlank()) ? userSlug : name;
        String clean = base.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        if (clean.isBlank()) {
            clean = "destination";
        }

        String candidate = clean;
        int counter = 1;
        while (currentId == null
                ? destinationRepository.existsBySlug(candidate)
                : destinationRepository.existsBySlugAndIdNot(candidate, currentId)) {
            candidate = clean + "-" + counter;
            counter++;
        }
        return candidate;
    }

    private String resolveRegionLabel(String region, String currentLabel) {
        if (currentLabel != null && !currentLabel.isBlank()) {
            return currentLabel.trim();
        }
        if (region == null) return "Sri Lanka";
        return switch (region.toLowerCase()) {
            case "cultural" -> "Cultural Triangle";
            case "hills" -> "Hill Country";
            case "south" -> "Southern Coast";
            case "wildlife" -> "Wildlife & Safaris";
            case "east" -> "Eastern Coast";
            default -> Character.toUpperCase(region.charAt(0)) + region.substring(1);
        };
    }

    private String cleanYoutubeUrl(String url) {
        if (url == null || url.isBlank()) return null;
        return url.trim();
    }
}
