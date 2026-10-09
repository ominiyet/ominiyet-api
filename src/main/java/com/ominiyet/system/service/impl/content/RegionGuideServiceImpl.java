package com.ominiyet.system.service.impl.content;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ominiyet.system.dto.request.content.RegionGuideRequest;
import com.ominiyet.system.dto.response.content.RegionGuideResponse;
import com.ominiyet.system.entity.content.RegionGuide;
import com.ominiyet.system.exceptions.ConflictException;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.RegionGuideRepository;
import com.ominiyet.system.service.content.RegionGuideService;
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
public class RegionGuideServiceImpl implements RegionGuideService {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final RegionGuideRepository regionGuideRepository;

    @Override
    @Transactional(readOnly = true)
    public List<RegionGuideResponse> getActiveRegionGuides() {
        return regionGuideRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(RegionGuideResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegionGuideResponse> getAllRegionGuides() {
        return regionGuideRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(RegionGuideResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RegionGuideResponse getRegionGuideById(UUID id) {
        RegionGuide entity = regionGuideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Region guide not found with ID: " + id));
        return RegionGuideResponse.fromEntity(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RegionGuideResponse getRegionGuideBySlug(String slug) {
        RegionGuide entity = regionGuideRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Region guide not found with slug: " + slug));
        return RegionGuideResponse.fromEntity(entity);
    }

    @Override
    @Transactional
    public RegionGuideResponse createRegionGuide(RegionGuideRequest request) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getName().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        } else {
            slug = slug.toLowerCase().trim().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        if (regionGuideRepository.existsBySlug(slug)) {
            throw new ConflictException("A region with slug '" + slug + "' already exists.");
        }

        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<RegionGuide> all = regionGuideRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        String destinationsJson = request.getDestinationsJson();
        if ((destinationsJson == null || destinationsJson.isBlank()) && request.getDestinations() != null) {
            try {
                destinationsJson = OBJECT_MAPPER.writeValueAsString(request.getDestinations());
            } catch (Exception e) {
                log.warn("Failed to serialize destinations: {}", e.getMessage());
            }
        }

        RegionGuide entity = RegionGuide.builder()
                .slug(slug)
                .name(request.getName().trim())
                .province(request.getProvince().trim())
                .subtitle(request.getSubtitle().trim())
                .days(request.getDays().trim())
                .icon(request.getIcon().trim())
                .associatedDistrictIds(request.getAssociatedDistrictIds())
                .pinX(request.getPinX())
                .pinY(request.getPinY())
                .pinLabel(request.getPinLabel())
                .overview(request.getOverview())
                .tags(request.getTags())
                .destinationsJson(destinationsJson)
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        entity = regionGuideRepository.save(entity);
        log.info("Created RegionGuide: {} (ID: {})", entity.getName(), entity.getId());
        return RegionGuideResponse.fromEntity(entity);
    }

    @Override
    @Transactional
    public RegionGuideResponse updateRegionGuide(UUID id, RegionGuideRequest request) {
        RegionGuide entity = regionGuideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Region guide not found with ID: " + id));

        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getName().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        } else {
            slug = slug.toLowerCase().trim().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        if (regionGuideRepository.existsBySlugAndIdNot(slug, id)) {
            throw new ConflictException("Another region with slug '" + slug + "' already exists.");
        }

        String destinationsJson = request.getDestinationsJson();
        if ((destinationsJson == null || destinationsJson.isBlank()) && request.getDestinations() != null) {
            try {
                destinationsJson = OBJECT_MAPPER.writeValueAsString(request.getDestinations());
            } catch (Exception e) {
                log.warn("Failed to serialize destinations: {}", e.getMessage());
            }
        }

        entity.setSlug(slug);
        entity.setName(request.getName().trim());
        entity.setProvince(request.getProvince().trim());
        entity.setSubtitle(request.getSubtitle().trim());
        entity.setDays(request.getDays().trim());
        entity.setIcon(request.getIcon().trim());
        entity.setAssociatedDistrictIds(request.getAssociatedDistrictIds());
        entity.setPinX(request.getPinX());
        entity.setPinY(request.getPinY());
        entity.setPinLabel(request.getPinLabel());
        entity.setOverview(request.getOverview());
        entity.setTags(request.getTags());
        entity.setDestinationsJson(destinationsJson);
        entity.setYoutubeVideoUrl(request.getYoutubeVideoUrl());

        if (request.getDisplayOrder() != null) {
            entity.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            entity.setActive(request.getIsActive());
        }

        entity = regionGuideRepository.save(entity);
        log.info("Updated RegionGuide: {} (ID: {})", entity.getName(), entity.getId());
        return RegionGuideResponse.fromEntity(entity);
    }

    @Override
    @Transactional
    public void deleteRegionGuide(UUID id) {
        RegionGuide entity = regionGuideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Region guide not found with ID: " + id));
        regionGuideRepository.delete(entity);
        log.info("Deleted RegionGuide ID: {}", id);
    }

    @Override
    @Transactional
    public RegionGuideResponse toggleActive(UUID id) {
        RegionGuide entity = regionGuideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Region guide not found with ID: " + id));
        entity.setActive(!entity.isActive());
        entity = regionGuideRepository.save(entity);
        log.info("Toggled RegionGuide ID {} visibility to: {}", id, entity.isActive());
        return RegionGuideResponse.fromEntity(entity);
    }

    @Override
    @Transactional
    public void reorderRegionGuides(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            regionGuideRepository.findById(id).ifPresent(entity -> {
                entity.setDisplayOrder(newOrder);
                regionGuideRepository.save(entity);
            });
        }
        log.info("Reordered {} region guides", orderedIds.size());
    }
}
