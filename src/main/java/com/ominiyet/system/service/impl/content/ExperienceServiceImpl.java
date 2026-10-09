package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.ExperienceRequest;
import com.ominiyet.system.dto.response.content.ExperienceResponse;
import com.ominiyet.system.entity.content.Experience;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.ExperienceRepository;
import com.ominiyet.system.service.content.ExperienceService;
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
public class ExperienceServiceImpl implements ExperienceService {

    private final ExperienceRepository experienceRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ExperienceResponse> getActiveExperiences() {
        return experienceRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(ExperienceResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExperienceResponse> getAllExperiences() {
        return experienceRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(ExperienceResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ExperienceResponse getExperienceById(UUID id) {
        Experience exp = experienceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Experience not found with ID: " + id));
        return ExperienceResponse.fromEntity(exp);
    }

    @Override
    @Transactional(readOnly = true)
    public ExperienceResponse getExperienceBySlug(String slug) {
        Experience exp = experienceRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Experience not found with slug: " + slug));
        return ExperienceResponse.fromEntity(exp);
    }

    @Override
    @Transactional
    public ExperienceResponse createExperience(ExperienceRequest request) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getTitle().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<Experience> all = experienceRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        Experience exp = Experience.builder()
                .slug(slug)
                .icon(request.getIcon().trim())
                .title(request.getTitle().trim())
                .description(request.getDescription().trim())
                .badge(request.getBadge())
                .imageUrl(request.getImageUrl().trim())
                .galleryImages(request.getGalleryImages())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .details(request.getDetails())
                .targetLink(request.getTargetLink())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        exp = experienceRepository.save(exp);
        log.info("Created Experience: {} (ID: {})", exp.getTitle(), exp.getId());
        return ExperienceResponse.fromEntity(exp);
    }

    @Override
    @Transactional
    public ExperienceResponse updateExperience(UUID id, ExperienceRequest request) {
        Experience exp = experienceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Experience not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            exp.setSlug(request.getSlug().trim());
        }
        exp.setIcon(request.getIcon().trim());
        exp.setTitle(request.getTitle().trim());
        exp.setDescription(request.getDescription().trim());
        exp.setBadge(request.getBadge());
        exp.setImageUrl(request.getImageUrl().trim());
        exp.setGalleryImages(request.getGalleryImages());
        exp.setYoutubeVideoUrl(request.getYoutubeVideoUrl());
        exp.setDetails(request.getDetails());
        exp.setTargetLink(request.getTargetLink());

        if (request.getDisplayOrder() != null) {
            exp.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            exp.setActive(request.getIsActive());
        }

        exp = experienceRepository.save(exp);
        log.info("Updated Experience: {} (ID: {})", exp.getTitle(), exp.getId());
        return ExperienceResponse.fromEntity(exp);
    }

    @Override
    @Transactional
    public void deleteExperience(UUID id) {
        if (!experienceRepository.existsById(id)) {
            throw new NotFoundException("Experience not found with ID: " + id);
        }
        experienceRepository.deleteById(id);
        log.info("Deleted Experience with ID: {}", id);
    }

    @Override
    @Transactional
    public ExperienceResponse toggleActive(UUID id) {
        Experience exp = experienceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Experience not found with ID: " + id));
        exp.setActive(!exp.isActive());
        exp = experienceRepository.save(exp);
        log.info("Toggled Experience visibility: {} to {}", exp.getTitle(), exp.isActive());
        return ExperienceResponse.fromEntity(exp);
    }

    @Override
    @Transactional
    public void reorderExperiences(List<UUID> ids) {
        for (int i = 0; i < ids.size(); i++) {
            UUID id = ids.get(i);
            int order = i + 1;
            experienceRepository.findById(id).ifPresent(e -> {
                e.setDisplayOrder(order);
                experienceRepository.save(e);
            });
        }
        log.info("Reordered {} experiences", ids.size());
    }
}
