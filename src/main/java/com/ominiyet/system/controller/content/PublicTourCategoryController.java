package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.TourCategoryResponse;
import com.ominiyet.system.service.content.TourCategoryService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/tour-categories")
@RequiredArgsConstructor
@Slf4j
public class PublicTourCategoryController {

    private final TourCategoryService tourCategoryService;

    /**
     * Get all active categories sorted by display order.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<TourCategoryResponse>>> getActiveCategories() {
        List<TourCategoryResponse> categories = tourCategoryService.getActiveCategories();
        return ResponseEntity.ok(ApiResponse.ok("Active tour categories retrieved successfully.", categories));
    }

    /**
     * Get category by ID or slug.
     */
    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<TourCategoryResponse>> getCategory(@PathVariable String idOrSlug) {
        TourCategoryResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = tourCategoryService.getCategoryById(id);
        } catch (IllegalArgumentException e) {
            response = tourCategoryService.getCategoryBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Tour category retrieved successfully.", response));
    }
}
