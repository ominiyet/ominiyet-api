package com.ominiyet.system.service.core.impl;

import com.ominiyet.system.dto.request.core.VisitorTrackRequest;
import com.ominiyet.system.dto.response.core.VisitorResponse;
import com.ominiyet.system.dto.response.core.VisitorStatsResponse;
import com.ominiyet.system.entity.core.VisitorLog;
import com.ominiyet.system.repository.core.VisitorLogRepository;
import com.ominiyet.system.service.core.VisitorService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class VisitorServiceImpl implements VisitorService {

    private final VisitorLogRepository visitorLogRepository;

    @Override
    @Transactional
    public VisitorResponse recordVisit(VisitorTrackRequest request, HttpServletRequest httpRequest) {
        String clientIp = extractClientIp(httpRequest);
        String userAgent = request.getUserAgent();
        if (userAgent == null || userAgent.isBlank()) {
            userAgent = httpRequest.getHeader("User-Agent");
        }

        String device = request.getDevice();
        if ((device == null || device.isBlank()) && userAgent != null) {
            String uaLower = userAgent.toLowerCase();
            if (uaLower.contains("mobile") || uaLower.contains("android") || uaLower.contains("iphone")) {
                device = "Mobile";
            } else if (uaLower.contains("ipad") || uaLower.contains("tablet")) {
                device = "Tablet";
            } else {
                device = "Desktop";
            }
        }

        VisitorLog visitorLog = VisitorLog.builder()
                .ipAddress(clientIp)
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .accuracy(request.getAccuracy())
                .city(request.getCity())
                .country(request.getCountry())
                .countryCode(request.getCountryCode())
                .pageUrl(request.getPageUrl())
                .referrer(request.getReferrer())
                .userAgent(userAgent != null && userAgent.length() > 500 ? userAgent.substring(0, 500) : userAgent)
                .device(device)
                .build();

        VisitorLog saved = visitorLogRepository.save(visitorLog);
        log.info("Recorded visitor [id={}, ip={}, lat={}, lng={}, acc={}]", saved.getId(), clientIp, saved.getLatitude(), saved.getLongitude(), saved.getAccuracy());
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VisitorResponse> getRecentVisitors(int limit) {
        int max = limit > 0 ? limit : 100;
        return visitorLogRepository.findAllByOrderByVisitedAtDesc(PageRequest.of(0, max))
                .getContent()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VisitorStatsResponse getVisitorStats() {
        LocalDateTime startOfToday = LocalDate.now().atStartOfDay();
        long totalVisits = visitorLogRepository.count();
        long todayVisits = visitorLogRepository.countByVisitedAtAfter(startOfToday);
        long withCoordinates = visitorLogRepository.countByLatitudeIsNotNullAndLongitudeIsNotNull();
        long uniqueVisitors = visitorLogRepository.countDistinctIpAddress();

        return VisitorStatsResponse.builder()
                .totalVisits(totalVisits)
                .todayVisits(todayVisits)
                .withCoordinatesCount(withCoordinates)
                .uniqueVisitorsCount(uniqueVisitors)
                .build();
    }

    @Override
    @Transactional
    public void deleteVisitor(java.util.UUID id) {
        visitorLogRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void clearAllVisitors() {
        visitorLogRepository.deleteAll();
    }

    private String extractClientIp(HttpServletRequest request) {
        if (request == null) return "unknown";
        String[] headers = {
                "X-Forwarded-For",
                "Proxy-Client-IP",
                "WL-Proxy-Client-IP",
                "HTTP_CLIENT_IP",
                "HTTP_X_FORWARDED_FOR"
        };
        for (String header : headers) {
            String ip = request.getHeader(header);
            if (ip != null && !ip.isBlank() && !"unknown".equalsIgnoreCase(ip)) {
                if (ip.contains(",")) {
                    return ip.split(",")[0].trim();
                }
                return ip.trim();
            }
        }
        return request.getRemoteAddr();
    }

    private VisitorResponse mapToResponse(VisitorLog entity) {
        return VisitorResponse.builder()
                .id(entity.getId())
                .ipAddress(entity.getIpAddress())
                .latitude(entity.getLatitude())
                .longitude(entity.getLongitude())
                .accuracy(entity.getAccuracy())
                .city(entity.getCity())
                .country(entity.getCountry())
                .countryCode(entity.getCountryCode())
                .pageUrl(entity.getPageUrl())
                .referrer(entity.getReferrer())
                .userAgent(entity.getUserAgent())
                .device(entity.getDevice())
                .visitedAt(entity.getVisitedAt() != null ? entity.getVisitedAt() : LocalDateTime.now())
                .build();
    }
}
