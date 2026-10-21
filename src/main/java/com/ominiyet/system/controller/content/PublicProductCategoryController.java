package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.ProductCategoryResponse;
import com.ominiyet.system.service.content.ProductCategoryService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/product-categories")
@RequiredArgsConstructor
@Slf4j
public class PublicProductCategoryController {

    private final ProductCategoryService productCategoryService;

    /**
     * Get all active product categories sorted by display order.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductCategoryResponse>>> getActiveCategories() {
        List<ProductCategoryResponse> categories = productCategoryService.getActiveCategories();
        return ResponseEntity.ok(ApiResponse.ok("Active product categories retrieved successfully.", categories));
    }

    /**
     * Get product category by ID or slug.
     */
    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<ProductCategoryResponse>> getCategory(@PathVariable String idOrSlug) {
        ProductCategoryResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = productCategoryService.getCategoryById(id);
        } catch (IllegalArgumentException e) {
            response = productCategoryService.getCategoryBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Product category retrieved successfully.", response));
    }
}
