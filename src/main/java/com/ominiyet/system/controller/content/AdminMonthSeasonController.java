package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.MonthSeasonRequest;
import com.ominiyet.system.dto.response.content.MonthSeasonResponse;
import com.ominiyet.system.service.content.MonthSeasonService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/seasons")
@RequiredArgsConstructor
@Slf4j
public class AdminMonthSeasonController {

    private final MonthSeasonService monthSeasonService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<MonthSeasonResponse>>> getAllSeasons() {
        List<MonthSeasonResponse> seasons = monthSeasonService.getAllSeasons();
        return ResponseEntity.ok(ApiResponse.ok("All month seasons retrieved successfully.", seasons));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<MonthSeasonResponse>> getSeasonById(@PathVariable UUID id) {
        MonthSeasonResponse response = monthSeasonService.getSeasonById(id);
        return ResponseEntity.ok(ApiResponse.ok("Month season retrieved successfully.", response));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<MonthSeasonResponse>> createSeason(
            @Valid @RequestBody MonthSeasonRequest request) {
        log.info("Admin creating month season: {}", request.getMonthCode());
        MonthSeasonResponse response = monthSeasonService.createSeason(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Month season created successfully.", response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<MonthSeasonResponse>> updateSeason(
            @PathVariable UUID id,
            @Valid @RequestBody MonthSeasonRequest request) {
        log.info("Admin updating month season ID {}: {}", id, request.getMonthCode());
        MonthSeasonResponse response = monthSeasonService.updateSeason(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Month season updated successfully.", response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteSeason(@PathVariable UUID id) {
        log.info("Admin deleting month season ID: {}", id);
        monthSeasonService.deleteSeason(id);
        return ResponseEntity.ok(ApiResponse.ok("Month season deleted successfully.", null));
    }

    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<MonthSeasonResponse>> toggleActive(@PathVariable UUID id) {
        MonthSeasonResponse response = monthSeasonService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok("Month season visibility toggled successfully.", response));
    }

    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderSeasons(@RequestBody List<UUID> ids) {
        monthSeasonService.reorderSeasons(ids);
        return ResponseEntity.ok(ApiResponse.ok("Month seasons reordered successfully.", null));
    }
}
