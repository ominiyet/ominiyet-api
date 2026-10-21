package com.ominiyet.system.service.core;

import com.ominiyet.system.dto.request.core.VisitorTrackRequest;
import com.ominiyet.system.dto.response.core.VisitorResponse;
import com.ominiyet.system.dto.response.core.VisitorStatsResponse;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.UUID;

public interface VisitorService {
    VisitorResponse recordVisit(VisitorTrackRequest request, HttpServletRequest httpRequest);
    List<VisitorResponse> getRecentVisitors(int limit);
    VisitorStatsResponse getVisitorStats();
    void deleteVisitor(UUID id);
    void clearAllVisitors();
}
