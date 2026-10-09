package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.UnmissableSpotRequest;
import com.ominiyet.system.dto.response.content.UnmissableSpotResponse;
import com.ominiyet.system.entity.content.UnmissableSpot;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.UnmissableSpotRepository;
import com.ominiyet.system.service.content.UnmissableSpotService;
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
public class UnmissableSpotServiceImpl implements UnmissableSpotService {

    private final UnmissableSpotRepository unmissableSpotRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UnmissableSpotResponse> getActiveSpots() {
        return unmissableSpotRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(UnmissableSpotResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UnmissableSpotResponse> getAllSpots() {
        return unmissableSpotRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(UnmissableSpotResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UnmissableSpotResponse getSpotById(UUID id) {
        UnmissableSpot spot = unmissableSpotRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unmissable spot not found with ID: " + id));
        return UnmissableSpotResponse.fromEntity(spot);
    }

    @Override
    @Transactional
    public UnmissableSpotResponse createSpot(UnmissableSpotRequest request) {
        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<UnmissableSpot> all = unmissableSpotRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        UnmissableSpot spot = UnmissableSpot.builder()
                .spotNumber(request.getSpotNumber().trim())
                .tag(request.getTag().trim())
                .title(request.getTitle().trim())
                .sub(request.getSub())
                .imageUrl(request.getImageUrl().trim())
                .badgeText(request.getBadgeText())
                .badgeColor(request.getBadgeColor())
                .link(request.getLink())
                .destinationSlug(request.getDestinationSlug())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        spot = unmissableSpotRepository.save(spot);
        log.info("Created UnmissableSpot: {} (ID: {})", spot.getTitle(), spot.getId());
        return UnmissableSpotResponse.fromEntity(spot);
    }

    @Override
    @Transactional
    public UnmissableSpotResponse updateSpot(UUID id, UnmissableSpotRequest request) {
        UnmissableSpot spot = unmissableSpotRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unmissable spot not found with ID: " + id));

        spot.setSpotNumber(request.getSpotNumber().trim());
        spot.setTag(request.getTag().trim());
        spot.setTitle(request.getTitle().trim());
        spot.setSub(request.getSub());
        spot.setImageUrl(request.getImageUrl().trim());
        spot.setBadgeText(request.getBadgeText());
        spot.setBadgeColor(request.getBadgeColor());
        spot.setLink(request.getLink());
        spot.setDestinationSlug(request.getDestinationSlug());
        spot.setYoutubeVideoUrl(request.getYoutubeVideoUrl());

        if (request.getDisplayOrder() != null) {
            spot.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            spot.setActive(request.getIsActive());
        }

        spot = unmissableSpotRepository.save(spot);
        log.info("Updated UnmissableSpot: {} (ID: {})", spot.getTitle(), spot.getId());
        return UnmissableSpotResponse.fromEntity(spot);
    }

    @Override
    @Transactional
    public void deleteSpot(UUID id) {
        if (!unmissableSpotRepository.existsById(id)) {
            throw new NotFoundException("Unmissable spot not found with ID: " + id);
        }
        unmissableSpotRepository.deleteById(id);
        log.info("Deleted UnmissableSpot with ID: {}", id);
    }

    @Override
    @Transactional
    public UnmissableSpotResponse toggleActive(UUID id) {
        UnmissableSpot spot = unmissableSpotRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Unmissable spot not found with ID: " + id));
        spot.setActive(!spot.isActive());
        spot = unmissableSpotRepository.save(spot);
        log.info("Toggled active status of UnmissableSpot: {} to {}", spot.getTitle(), spot.isActive());
        return UnmissableSpotResponse.fromEntity(spot);
    }

    @Override
    @Transactional
    public void reorderSpots(List<UUID> spotIds) {
        for (int i = 0; i < spotIds.size(); i++) {
            UUID id = spotIds.get(i);
            int order = i + 1;
            unmissableSpotRepository.findById(id).ifPresent(s -> {
                s.setDisplayOrder(order);
                unmissableSpotRepository.save(s);
            });
        }
        log.info("Reordered {} unmissable spots", spotIds.size());
    }
}
