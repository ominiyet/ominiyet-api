package com.ominiyet.system.dto.response.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VisitorStatsResponse {
    private long totalVisits;
    private long todayVisits;
    private long withCoordinatesCount;
    private long uniqueVisitorsCount;
}
