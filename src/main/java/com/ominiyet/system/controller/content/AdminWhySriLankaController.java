package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.WhySriLankaRequest;
import com.ominiyet.system.dto.response.content.WhySriLankaResponse;
import com.ominiyet.system.service.content.WhySriLankaService;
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
@RequestMapping("/api/v1/admin/why-sri-lanka")
@Slf4j
public class AdminWhySriLankaController {

    private final WhySriLankaService whySriLankaService;

    public AdminWhySriLankaController(WhySriLankaService whySriLankaService) {
        this.whySriLankaService = whySriLankaService;
    }

    /**
     * Get all reasons (Active and Inactive) for Admin/Host console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<WhySriLankaResponse>>> getAllReasons() {
        List<WhySriLankaResponse> reasons = whySriLankaService.getAllReasons();
        return ResponseEntity.ok(ApiResponse.ok("All Why Sri Lanka reasons retrieved successfully.", reasons));
    }

    /**
     * Get reason details by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhySriLankaResponse>> getReasonById(@PathVariable UUID id) {
        WhySriLankaResponse reason = whySriLankaService.getReasonById(id);
        return ResponseEntity.ok(ApiResponse.ok("Reason retrieved successfully.", reason));
    }

    /**
     * Create a new reason with location, coordinates, images, and property details.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhySriLankaResponse>> createReason(
            @Valid @RequestBody WhySriLankaRequest request) {
        log.info("Admin creating Why Sri Lanka reason: {}", request.getTitle());
        WhySriLankaResponse response = whySriLankaService.createReason(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Why Sri Lanka reason created successfully.", response));
    }

    /**
     * Update an existing reason.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhySriLankaResponse>> updateReason(
            @PathVariable UUID id,
            @Valid @RequestBody WhySriLankaRequest request) {
        log.info("Admin updating Why Sri Lanka reason ID: {}", id);
        WhySriLankaResponse response = whySriLankaService.updateReason(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Why Sri Lanka reason updated successfully.", response));
    }

    /**
     * Delete a reason.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteReason(@PathVariable UUID id) {
        log.info("Admin deleting Why Sri Lanka reason ID: {}", id);
        whySriLankaService.deleteReason(id);
        return ResponseEntity.ok(ApiResponse.ok("Why Sri Lanka reason deleted successfully.", null));
    }

    /**
     * Quick toggle active status for a reason.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<WhySriLankaResponse>> toggleActive(@PathVariable UUID id) {
        WhySriLankaResponse response = whySriLankaService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Why Sri Lanka reason is now " + (response.isActive() ? "Active" : "Inactive") + ".",
                response
        ));
    }

    /**
     * Reorder reasons.
     */
    @PostMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderReasons(@RequestBody List<UUID> orderedIds) {
        whySriLankaService.reorderReasons(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Reasons display order updated successfully.", null));
    }
}
