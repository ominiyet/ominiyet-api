package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.TourCategoryRequest;
import com.ominiyet.system.dto.response.content.TourCategoryResponse;
import com.ominiyet.system.service.content.TourCategoryService;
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
@RequestMapping("/api/v1/admin/tour-categories")
@RequiredArgsConstructor
@Slf4j
public class AdminTourCategoryController {

    private final TourCategoryService tourCategoryService;

    /**
     * Get all categories for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<TourCategoryResponse>>> getAllCategories() {
        List<TourCategoryResponse> categories = tourCategoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.ok("All tour categories retrieved successfully.", categories));
    }

    /**
     * Get category by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourCategoryResponse>> getCategoryById(@PathVariable UUID id) {
        TourCategoryResponse response = tourCategoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour category retrieved successfully.", response));
    }

    /**
     * Create a new category.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourCategoryResponse>> createCategory(
            @Valid @RequestBody TourCategoryRequest request) {
        log.info("Admin creating tour category: {}", request.getName());
        TourCategoryResponse response = tourCategoryService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Tour category created successfully.", response));
    }

    /**
     * Update an existing category.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourCategoryResponse>> updateCategory(
            @PathVariable UUID id,
            @Valid @RequestBody TourCategoryRequest request) {
        log.info("Admin updating tour category ID {}: {}", id, request.getName());
        TourCategoryResponse response = tourCategoryService.updateCategory(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Tour category updated successfully.", response));
    }

    /**
     * Delete category by ID.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable UUID id) {
        log.info("Admin deleting tour category ID: {}", id);
        tourCategoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.ok("Tour category deleted successfully.", null));
    }

    /**
     * Toggle active status.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<TourCategoryResponse>> toggleActive(@PathVariable UUID id) {
        TourCategoryResponse response = tourCategoryService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Tour category status changed to " + (response.isActive() ? "Active" : "Inactive"),
                response
        ));
    }

    /**
     * Reorder tour categories.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderCategories(@RequestBody List<UUID> orderedIds) {
        tourCategoryService.reorderCategories(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Tour categories reordered successfully.", null));
    }
}
