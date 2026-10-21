package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.KidActivityRequest;
import com.ominiyet.system.dto.response.content.KidActivityResponse;
import com.ominiyet.system.entity.content.KidActivity;
import com.ominiyet.system.exceptions.ConflictException;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.KidActivityRepository;
import com.ominiyet.system.service.content.KidActivityService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class KidActivityServiceImpl implements KidActivityService {

    private final KidActivityRepository repository;

    private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");


    @Override
    @Transactional(readOnly = true)
    public List<KidActivityResponse> getPublicActiveActivities() {
        return repository.findByActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<KidActivityResponse> getAllActivities() {
        return repository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public KidActivityResponse getActivityById(UUID id) {
        KidActivity act = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kid activity not found with ID: " + id));
        return mapToResponse(act);
    }

    @Override
    @Transactional(readOnly = true)
    public KidActivityResponse getActivityBySlug(String slugOrId) {
        KidActivity act = repository.findBySlug(slugOrId)
                .or(() -> {
                    try {
                        return repository.findById(UUID.fromString(slugOrId));
                    } catch (IllegalArgumentException e) {
                        return Optional.empty();
                    }
                })
                .orElseThrow(() -> new NotFoundException("Kid activity not found with slug or ID: " + slugOrId));
        return mapToResponse(act);
    }

    @Override
    @Transactional
    public KidActivityResponse createActivity(KidActivityRequest request) {
        String slug = (request.getSlug() != null && !request.getSlug().isBlank())
                ? slugify(request.getSlug())
                : slugify(request.getTitle());

        String uniqueSlug = slug;
        int counter = 1;
        while (repository.existsBySlug(uniqueSlug)) {
            uniqueSlug = slug + "-" + counter++;
        }

        int displayOrder = request.getDisplayOrder() != null
                ? request.getDisplayOrder()
                : (int) repository.count() + 1;

        KidActivity act = KidActivity.builder()
                .title(request.getTitle())
                .slug(uniqueSlug)
                .subTitle(request.getSubTitle())
                .category(request.getCategory() != null ? request.getCategory() : "Wildlife & Nature")
                .ageGroup(request.getAgeGroup() != null ? request.getAgeGroup() : "All Ages")
                .duration(request.getDuration() != null ? request.getDuration() : "2 Hours")
                .location(request.getLocation() != null ? request.getLocation() : "Southern Coast")
                .price(null)
                .badge(request.getBadge())
                .primaryImage(request.getPrimaryImage())
                .galleryImages(request.getGalleryImages())
                .videoUrl(request.getVideoUrl())
                .features(request.getFeatures())
                .notAllowedThings(request.getNotAllowedThings())
                .overview(request.getOverview())
                .displayOrder(displayOrder)
                .active(request.getActive() == null || request.getActive())
                .build();

        KidActivity saved = repository.save(act);
        log.info("Created kid activity: {} ({})", saved.getTitle(), saved.getId());
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public KidActivityResponse updateActivity(UUID id, KidActivityRequest request) {
        KidActivity act = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kid activity not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            String newSlug = slugify(request.getSlug());
            if (!newSlug.equalsIgnoreCase(act.getSlug()) && repository.existsBySlug(newSlug)) {
                throw new ConflictException("Slug already in use: " + newSlug);
            }
            act.setSlug(newSlug);
        }

        act.setTitle(request.getTitle());
        act.setSubTitle(request.getSubTitle());
        act.setCategory(request.getCategory());
        act.setAgeGroup(request.getAgeGroup());
        act.setDuration(request.getDuration());
        act.setLocation(request.getLocation());
        act.setPrice(null);
        act.setBadge(request.getBadge());
        act.setPrimaryImage(request.getPrimaryImage());
        act.setGalleryImages(request.getGalleryImages());
        act.setVideoUrl(request.getVideoUrl());
        act.setFeatures(request.getFeatures());
        act.setNotAllowedThings(request.getNotAllowedThings());
        act.setOverview(request.getOverview());

        if (request.getDisplayOrder() != null) {
            act.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            act.setActive(request.getActive());
        }

        KidActivity updated = repository.save(act);
        log.info("Updated kid activity: {} ({})", updated.getTitle(), updated.getId());
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void deleteActivity(UUID id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Kid activity not found with ID: " + id);
        }
        repository.deleteById(id);
        log.info("Deleted kid activity ID: {}", id);
    }

    @Override
    @Transactional
    public KidActivityResponse toggleActive(UUID id) {
        KidActivity act = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kid activity not found with ID: " + id));
        act.setActive(!act.isActive());
        KidActivity updated = repository.save(act);
        log.info("Toggled active status for kid activity {}: {}", id, updated.isActive());
        return mapToResponse(updated);
    }

    @Override
    @Transactional
    public void reorderActivities(List<UUID> orderedIds) {
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            repository.findById(id).ifPresent(act -> {
                act.setDisplayOrder(newOrder);
                repository.save(act);
            });
        }
    }

    private KidActivityResponse mapToResponse(KidActivity act) {
        List<String> featureList = (act.getFeatures() != null && !act.getFeatures().isBlank())
                ? Arrays.stream(act.getFeatures().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> notAllowedList = (act.getNotAllowedThings() != null && !act.getNotAllowedThings().isBlank())
                ? Arrays.stream(act.getNotAllowedThings().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> galleryImageList = (act.getGalleryImages() != null && !act.getGalleryImages().isBlank())
                ? Arrays.stream(act.getGalleryImages().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        return KidActivityResponse.builder()
                .id(act.getId())
                .slug(act.getSlug())
                .title(act.getTitle())
                .subTitle(act.getSubTitle())
                .category(act.getCategory())
                .ageGroup(act.getAgeGroup())
                .duration(act.getDuration())
                .location(act.getLocation())
                .price(null)
                .badge(act.getBadge())
                .primaryImage(act.getPrimaryImage())
                .galleryImages(act.getGalleryImages())
                .galleryImageList(galleryImageList)
                .videoUrl(act.getVideoUrl())
                .features(act.getFeatures())
                .featureList(featureList)
                .notAllowedThings(act.getNotAllowedThings())
                .notAllowedList(notAllowedList)
                .overview(act.getOverview())
                .displayOrder(act.getDisplayOrder())
                .active(act.isActive())
                .createdAt(act.getCreatedAt())
                .updatedAt(act.getUpdatedAt())
                .build();
    }

    private static String slugify(String input) {
        if (input == null || input.isBlank()) {
            return "activity-" + UUID.randomUUID().toString().substring(0, 8);
        }
        String nowhitespace = WHITESPACE.matcher(input.trim()).replaceAll("-");
        String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD);
        String slug = NONLATIN.matcher(normalized).replaceAll("");
        return slug.toLowerCase(Locale.ENGLISH).replaceAll("-{2,}", "-").replaceAll("^-|-$", "");
    }
}
