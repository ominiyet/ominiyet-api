package com.ominiyet.system.controller.core;

import com.ominiyet.system.dto.response.core.VisitorResponse;
import com.ominiyet.system.dto.response.core.VisitorStatsResponse;
import com.ominiyet.system.service.core.VisitorService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/visitors")
@RequiredArgsConstructor
@Slf4j
public class AdminVisitorController {

    private final VisitorService visitorService;

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<VisitorResponse>>> getRecentVisitors(
            @RequestParam(defaultValue = "100") int limit) {
        List<VisitorResponse> visitors = visitorService.getRecentVisitors(limit);
        return ResponseEntity.ok(ApiResponse.ok("Visitors retrieved successfully.", visitors));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<VisitorStatsResponse>> getVisitorStats() {
        VisitorStatsResponse stats = visitorService.getVisitorStats();
        return ResponseEntity.ok(ApiResponse.ok("Visitor stats retrieved successfully.", stats));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteVisitor(@PathVariable java.util.UUID id) {
        visitorService.deleteVisitor(id);
        return ResponseEntity.ok(ApiResponse.ok("Visitor log deleted successfully.", null));
    }

    @DeleteMapping("/all")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> clearAllVisitors() {
        visitorService.clearAllVisitors();
        return ResponseEntity.ok(ApiResponse.ok("All visitor logs cleared successfully.", null));
    }
}
