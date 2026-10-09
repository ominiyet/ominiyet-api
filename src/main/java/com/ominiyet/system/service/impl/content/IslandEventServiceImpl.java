package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.IslandEventRequest;
import com.ominiyet.system.dto.response.content.IslandEventResponse;
import com.ominiyet.system.entity.content.IslandEvent;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.IslandEventRepository;
import com.ominiyet.system.service.content.IslandEventService;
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
public class IslandEventServiceImpl implements IslandEventService {

    private final IslandEventRepository islandEventRepository;

    @Override
    @Transactional(readOnly = true)
    public List<IslandEventResponse> getActiveEvents() {
        return islandEventRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(IslandEventResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<IslandEventResponse> getAllEvents() {
        return islandEventRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(IslandEventResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public IslandEventResponse getEventById(UUID id) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional(readOnly = true)
    public IslandEventResponse getEventBySlug(String slug) {
        IslandEvent event = islandEventRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Event not found with slug: " + slug));
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public IslandEventResponse createEvent(IslandEventRequest request) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getTitle().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<IslandEvent> all = islandEventRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        IslandEvent event = IslandEvent.builder()
                .slug(slug)
                .title(request.getTitle().trim())
                .dateText(request.getDateText().trim())
                .badgeText(request.getBadgeText())
                .icon(request.getIcon().trim())
                .description(request.getDescription().trim())
                .location(request.getLocation().trim())
                .imageUrl(request.getImageUrl())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .details(request.getDetails())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        event = islandEventRepository.save(event);
        log.info("Created IslandEvent: {} (ID: {})", event.getTitle(), event.getId());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public IslandEventResponse updateEvent(UUID id, IslandEventRequest request) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            event.setSlug(request.getSlug().trim());
        }
        event.setTitle(request.getTitle().trim());
        event.setDateText(request.getDateText().trim());
        event.setBadgeText(request.getBadgeText());
        event.setIcon(request.getIcon().trim());
        event.setDescription(request.getDescription().trim());
        event.setLocation(request.getLocation().trim());
        event.setImageUrl(request.getImageUrl());
        event.setYoutubeVideoUrl(request.getYoutubeVideoUrl());
        event.setDetails(request.getDetails());

        if (request.getDisplayOrder() != null) {
            event.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            event.setActive(request.getIsActive());
        }

        event = islandEventRepository.save(event);
        log.info("Updated IslandEvent: {} (ID: {})", event.getTitle(), event.getId());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public void deleteEvent(UUID id) {
        if (!islandEventRepository.existsById(id)) {
            throw new NotFoundException("Event not found with ID: " + id);
        }
        islandEventRepository.deleteById(id);
        log.info("Deleted IslandEvent with ID: {}", id);
    }

    @Override
    @Transactional
    public IslandEventResponse toggleActive(UUID id) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));
        event.setActive(!event.isActive());
        event = islandEventRepository.save(event);
        log.info("Toggled IslandEvent visibility: {} to {}", event.getTitle(), event.isActive());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public void reorderEvents(List<UUID> ids) {
        for (int i = 0; i < ids.size(); i++) {
            UUID id = ids.get(i);
            int order = i + 1;
            islandEventRepository.findById(id).ifPresent(e -> {
                e.setDisplayOrder(order);
                islandEventRepository.save(e);
            });
        }
        log.info("Reordered {} events", ids.size());
    }
}
