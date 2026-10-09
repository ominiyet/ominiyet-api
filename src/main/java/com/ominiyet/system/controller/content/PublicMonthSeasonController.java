package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.MonthSeasonResponse;
import com.ominiyet.system.service.content.MonthSeasonService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/seasons")
@RequiredArgsConstructor
public class PublicMonthSeasonController {

    private final MonthSeasonService monthSeasonService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<MonthSeasonResponse>>> getActiveSeasons() {
        List<MonthSeasonResponse> seasons = monthSeasonService.getActiveSeasons();
        return ResponseEntity.ok(ApiResponse.ok("Active month seasons retrieved successfully.", seasons));
    }
}
