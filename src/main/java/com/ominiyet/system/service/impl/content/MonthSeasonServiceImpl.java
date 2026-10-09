package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.MonthSeasonRequest;
import com.ominiyet.system.dto.response.content.MonthSeasonResponse;
import com.ominiyet.system.entity.content.MonthSeason;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.MonthSeasonRepository;
import com.ominiyet.system.service.content.MonthSeasonService;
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
public class MonthSeasonServiceImpl implements MonthSeasonService {

    private final MonthSeasonRepository monthSeasonRepository;

    @Override
    @Transactional(readOnly = true)
    public List<MonthSeasonResponse> getActiveSeasons() {
        return monthSeasonRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(MonthSeasonResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MonthSeasonResponse> getAllSeasons() {
        return monthSeasonRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(MonthSeasonResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MonthSeasonResponse getSeasonById(UUID id) {
        MonthSeason season = monthSeasonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Season not found with ID: " + id));
        return MonthSeasonResponse.fromEntity(season);
    }

    @Override
    @Transactional(readOnly = true)
    public MonthSeasonResponse getSeasonByMonthCode(String monthCode) {
        MonthSeason season = monthSeasonRepository.findByMonthCode(monthCode.toUpperCase())
                .orElseThrow(() -> new NotFoundException("Season not found with month code: " + monthCode));
        return MonthSeasonResponse.fromEntity(season);
    }

    @Override
    @Transactional
    public MonthSeasonResponse createSeason(MonthSeasonRequest request) {
        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<MonthSeason> all = monthSeasonRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        MonthSeason season = MonthSeason.builder()
                .monthCode(request.getMonthCode().toUpperCase().trim())
                .monthName(request.getMonthName().trim())
                .iconType(request.getIconType().trim())
                .temp(request.getTemp().trim())
                .rain(request.getRain().trim())
                .status(request.getStatus().toLowerCase().trim())
                .badge(request.getBadge())
                .climateGuide(request.getClimateGuide())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        season = monthSeasonRepository.save(season);
        log.info("Created MonthSeason: {} (ID: {})", season.getMonthCode(), season.getId());
        return MonthSeasonResponse.fromEntity(season);
    }

    @Override
    @Transactional
    public MonthSeasonResponse updateSeason(UUID id, MonthSeasonRequest request) {
        MonthSeason season = monthSeasonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Season not found with ID: " + id));

        season.setMonthCode(request.getMonthCode().toUpperCase().trim());
        season.setMonthName(request.getMonthName().trim());
        season.setIconType(request.getIconType().trim());
        season.setTemp(request.getTemp().trim());
        season.setRain(request.getRain().trim());
        season.setStatus(request.getStatus().toLowerCase().trim());
        season.setBadge(request.getBadge());
        season.setClimateGuide(request.getClimateGuide());

        if (request.getDisplayOrder() != null) {
            season.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            season.setActive(request.getIsActive());
        }

        season = monthSeasonRepository.save(season);
        log.info("Updated MonthSeason: {} (ID: {})", season.getMonthCode(), season.getId());
        return MonthSeasonResponse.fromEntity(season);
    }

    @Override
    @Transactional
    public void deleteSeason(UUID id) {
        if (!monthSeasonRepository.existsById(id)) {
            throw new NotFoundException("Season not found with ID: " + id);
        }
        monthSeasonRepository.deleteById(id);
        log.info("Deleted MonthSeason with ID: {}", id);
    }

    @Override
    @Transactional
    public MonthSeasonResponse toggleActive(UUID id) {
        MonthSeason season = monthSeasonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Season not found with ID: " + id));
        season.setActive(!season.isActive());
        season = monthSeasonRepository.save(season);
        log.info("Toggled MonthSeason visibility: {} to {}", season.getMonthCode(), season.isActive());
        return MonthSeasonResponse.fromEntity(season);
    }

    @Override
    @Transactional
    public void reorderSeasons(List<UUID> ids) {
        for (int i = 0; i < ids.size(); i++) {
            UUID id = ids.get(i);
            int order = i + 1;
            monthSeasonRepository.findById(id).ifPresent(s -> {
                s.setDisplayOrder(order);
                monthSeasonRepository.save(s);
            });
        }
        log.info("Reordered {} month seasons", ids.size());
    }
}
