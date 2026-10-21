package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.WhySriLankaRequest;
import com.ominiyet.system.dto.response.content.WhySriLankaResponse;
import com.ominiyet.system.entity.content.WhySriLankaReason;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.WhySriLankaRepository;
import com.ominiyet.system.service.content.WhySriLankaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class WhySriLankaServiceImpl implements WhySriLankaService {

    private final WhySriLankaRepository whySriLankaRepository;

    public WhySriLankaServiceImpl(WhySriLankaRepository whySriLankaRepository) {
        this.whySriLankaRepository = whySriLankaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<WhySriLankaResponse> getActiveReasons() {
        return whySriLankaRepository.findByIsActiveTrueOrderByDisplayOrderAsc().stream()
                .map(WhySriLankaResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<WhySriLankaResponse> getAllReasons() {
        return whySriLankaRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(WhySriLankaResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public WhySriLankaResponse getReasonById(UUID id) {
        WhySriLankaReason reason = whySriLankaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Why Sri Lanka reason not found with ID: " + id));
        return WhySriLankaResponse.fromEntity(reason);
    }

    @Override
    @Transactional
    public WhySriLankaResponse createReason(WhySriLankaRequest request) {
        int nextOrder = request.getDisplayOrder() != null ? request.getDisplayOrder() :
                (int) whySriLankaRepository.count() + 1;

        WhySriLankaReason reason = WhySriLankaReason.builder()
                .title(request.getTitle())
                .badge(request.getBadge())
                .icon(request.getIcon())
                .shortDescription(request.getShortDescription())
                .fullDescription(request.getFullDescription())
                .propertyDetails(request.getPropertyDetails())
                .locationName(request.getLocationName())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .imageUrl(request.getImageUrl())
                .videoUrl(request.getVideoUrl())
                .galleryImages(request.getGalleryImages())
                .bestTimeToVisit(request.getBestTimeToVisit())
                .displayOrder(nextOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        WhySriLankaReason saved = whySriLankaRepository.save(reason);
        log.info("Created Why Sri Lanka reason with ID: {}", saved.getId());
        return WhySriLankaResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public WhySriLankaResponse updateReason(UUID id, WhySriLankaRequest request) {
        WhySriLankaReason reason = whySriLankaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Why Sri Lanka reason not found with ID: " + id));

        reason.setTitle(request.getTitle());
        reason.setBadge(request.getBadge());
        reason.setIcon(request.getIcon());
        reason.setShortDescription(request.getShortDescription());
        reason.setFullDescription(request.getFullDescription());
        reason.setPropertyDetails(request.getPropertyDetails());
        reason.setLocationName(request.getLocationName());
        reason.setLatitude(request.getLatitude());
        reason.setLongitude(request.getLongitude());
        reason.setImageUrl(request.getImageUrl());
        reason.setVideoUrl(request.getVideoUrl());
        reason.setGalleryImages(request.getGalleryImages());
        reason.setBestTimeToVisit(request.getBestTimeToVisit());

        if (request.getDisplayOrder() != null) {
            reason.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            reason.setActive(request.getIsActive());
        }

        WhySriLankaReason updated = whySriLankaRepository.save(reason);
        log.info("Updated Why Sri Lanka reason with ID: {}", updated.getId());
        return WhySriLankaResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteReason(UUID id) {
        WhySriLankaReason reason = whySriLankaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Why Sri Lanka reason not found with ID: " + id));
        whySriLankaRepository.delete(reason);
        log.info("Deleted Why Sri Lanka reason with ID: {}", id);
    }

    @Override
    @Transactional
    public WhySriLankaResponse toggleActive(UUID id) {
        WhySriLankaReason reason = whySriLankaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Why Sri Lanka reason not found with ID: " + id));
        reason.setActive(!reason.isActive());
        WhySriLankaReason saved = whySriLankaRepository.save(reason);
        log.info("Toggled active status for Why Sri Lanka reason ID: {} to {}", id, saved.isActive());
        return WhySriLankaResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderReasons(List<UUID> orderedIds) {
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            whySriLankaRepository.findById(id).ifPresent(reason -> {
                reason.setDisplayOrder(newOrder);
                whySriLankaRepository.save(reason);
            });
        }
        log.info("Reordered {} reasons", orderedIds.size());
    }
}
