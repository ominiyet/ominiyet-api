package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.WhyOminiyetFeatureRequest;
import com.ominiyet.system.dto.request.content.WhyOminiyetSectionRequest;
import com.ominiyet.system.dto.response.content.WhyOminiyetFeatureResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetResponse;
import com.ominiyet.system.dto.response.content.WhyOminiyetSectionResponse;
import com.ominiyet.system.entity.content.WhyOminiyetFeature;
import com.ominiyet.system.entity.content.WhyOminiyetSection;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.WhyOminiyetFeatureRepository;
import com.ominiyet.system.repository.content.WhyOminiyetSectionRepository;
import com.ominiyet.system.service.content.WhyOminiyetService;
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
public class WhyOminiyetServiceImpl implements WhyOminiyetService {

    private final WhyOminiyetSectionRepository sectionRepository;
    private final WhyOminiyetFeatureRepository featureRepository;

    @Override
    @Transactional(readOnly = true)
    public WhyOminiyetResponse getPublicData() {
        WhyOminiyetSection section = getOrCreateDefaultSection();
        List<WhyOminiyetFeature> activeFeatures = featureRepository.findByIsActiveTrueOrderByDisplayOrderAsc();

        return WhyOminiyetResponse.builder()
                .section(mapToSectionResponse(section))
                .features(activeFeatures.stream().map(this::mapToFeatureResponse).collect(Collectors.toList()))
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public WhyOminiyetResponse getAdminData() {
        WhyOminiyetSection section = getOrCreateDefaultSection();
        List<WhyOminiyetFeature> allFeatures = featureRepository.findAllByOrderByDisplayOrderAsc();

        return WhyOminiyetResponse.builder()
                .section(mapToSectionResponse(section))
                .features(allFeatures.stream().map(this::mapToFeatureResponse).collect(Collectors.toList()))
                .build();
    }

    @Override
    @Transactional
    public WhyOminiyetSectionResponse updateSection(WhyOminiyetSectionRequest request) {
        WhyOminiyetSection section = getOrCreateDefaultSection();

        if (request.getTagline() != null) section.setTagline(request.getTagline());
        if (request.getHeading() != null) section.setHeading(request.getHeading());
        if (request.getSubheading() != null) section.setSubheading(request.getSubheading());
        if (request.getBadgeYears() != null) section.setBadgeYears(request.getBadgeYears());
        if (request.getBadgeTitle() != null) section.setBadgeTitle(request.getBadgeTitle());
        if (request.getBadgeSubtitle() != null) section.setBadgeSubtitle(request.getBadgeSubtitle());
        if (request.getBackImageUrl() != null) section.setBackImageUrl(request.getBackImageUrl());
        if (request.getFrontImageUrl() != null) section.setFrontImageUrl(request.getFrontImageUrl());

        WhyOminiyetSection saved = sectionRepository.save(section);
        log.info("Updated Why Ominiyet section configuration");
        return mapToSectionResponse(saved);
    }

    @Override
    @Transactional
    public WhyOminiyetFeatureResponse createFeature(WhyOminiyetFeatureRequest request) {
        int order = (request.getDisplayOrder() != null && request.getDisplayOrder() > 0)
                ? request.getDisplayOrder()
                : (int) featureRepository.count() + 1;

        WhyOminiyetFeature feature = WhyOminiyetFeature.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .icon(request.getIcon() != null ? request.getIcon() : "Compass")
                .iconBg(request.getIconBg() != null ? request.getIconBg() : "bg-teal-50")
                .iconColor(request.getIconColor() != null ? request.getIconColor() : "text-[#1A7A6E]")
                .displayOrder(order)
                .isActive(request.getIsActive() == null || request.getIsActive())
                .build();

        WhyOminiyetFeature saved = featureRepository.save(feature);
        log.info("Created Why Ominiyet feature: {}", saved.getTitle());
        return mapToFeatureResponse(saved);
    }

    @Override
    @Transactional
    public WhyOminiyetFeatureResponse updateFeature(UUID id, WhyOminiyetFeatureRequest request) {
        WhyOminiyetFeature feature = featureRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Feature not found with id: " + id));

        feature.setTitle(request.getTitle());
        feature.setDescription(request.getDescription());
        if (request.getIcon() != null) feature.setIcon(request.getIcon());
        if (request.getIconBg() != null) feature.setIconBg(request.getIconBg());
        if (request.getIconColor() != null) feature.setIconColor(request.getIconColor());
        if (request.getDisplayOrder() != null) feature.setDisplayOrder(request.getDisplayOrder());
        if (request.getIsActive() != null) feature.setActive(request.getIsActive());

        WhyOminiyetFeature updated = featureRepository.save(feature);
        log.info("Updated Why Ominiyet feature: {}", updated.getTitle());
        return mapToFeatureResponse(updated);
    }

    @Override
    @Transactional
    public void deleteFeature(UUID id) {
        WhyOminiyetFeature feature = featureRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Feature not found with id: " + id));
        featureRepository.delete(feature);
        log.info("Deleted Why Ominiyet feature: {}", id);
    }

    @Override
    @Transactional
    public WhyOminiyetFeatureResponse toggleFeatureActive(UUID id) {
        WhyOminiyetFeature feature = featureRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Feature not found with id: " + id));
        feature.setActive(!feature.isActive());
        WhyOminiyetFeature updated = featureRepository.save(feature);
        log.info("Toggled Why Ominiyet feature '{}' active status to {}", feature.getTitle(), feature.isActive());
        return mapToFeatureResponse(updated);
    }

    @Override
    @Transactional
    public void reorderFeatures(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;

        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            featureRepository.findById(id).ifPresent(f -> {
                f.setDisplayOrder(newOrder);
                featureRepository.save(f);
            });
        }
        log.info("Reordered {} Why Ominiyet features", orderedIds.size());
    }

    private WhyOminiyetSection getOrCreateDefaultSection() {
        return sectionRepository.findAll().stream().findFirst().orElseGet(() -> {
            WhyOminiyetSection def = WhyOminiyetSection.builder()
                    .tagline("WHY OMINIYET")
                    .heading("We Don't Just Book Trips. We Craft Memories.")
                    .subheading("Trusted by travellers from 40+ countries, our team lives and breathes Sri Lanka — and it shows in every itinerary we create.")
                    .badgeYears("10+")
                    .badgeTitle("Years of")
                    .badgeSubtitle("Island Expertise")
                    .backImageUrl("https://images.unsplash.com/photo-1544735716-392fe2489ffa?w=800&q=80")
                    .frontImageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&q=80")
                    .build();
            return sectionRepository.save(def);
        });
    }

    private WhyOminiyetSectionResponse mapToSectionResponse(WhyOminiyetSection s) {
        return WhyOminiyetSectionResponse.builder()
                .id(s.getId())
                .tagline(s.getTagline())
                .heading(s.getHeading())
                .subheading(s.getSubheading())
                .badgeYears(s.getBadgeYears())
                .badgeTitle(s.getBadgeTitle())
                .badgeSubtitle(s.getBadgeSubtitle())
                .backImageUrl(s.getBackImageUrl())
                .frontImageUrl(s.getFrontImageUrl())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }

    private WhyOminiyetFeatureResponse mapToFeatureResponse(WhyOminiyetFeature f) {
        return WhyOminiyetFeatureResponse.builder()
                .id(f.getId())
                .title(f.getTitle())
                .description(f.getDescription())
                .icon(f.getIcon())
                .iconBg(f.getIconBg())
                .iconColor(f.getIconColor())
                .displayOrder(f.getDisplayOrder())
                .active(f.isActive())
                .isActive(f.isActive())
                .createdAt(f.getCreatedAt())
                .updatedAt(f.getUpdatedAt())
                .build();
    }
}
