package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.MonthSeasonRequest;
import com.ominiyet.system.dto.response.content.MonthSeasonResponse;

import java.util.List;
import java.util.UUID;

public interface MonthSeasonService {

    List<MonthSeasonResponse> getActiveSeasons();

    List<MonthSeasonResponse> getAllSeasons();

    MonthSeasonResponse getSeasonById(UUID id);

    MonthSeasonResponse getSeasonByMonthCode(String monthCode);

    MonthSeasonResponse createSeason(MonthSeasonRequest request);

    MonthSeasonResponse updateSeason(UUID id, MonthSeasonRequest request);

    void deleteSeason(UUID id);

    MonthSeasonResponse toggleActive(UUID id);

    void reorderSeasons(List<UUID> ids);
}
