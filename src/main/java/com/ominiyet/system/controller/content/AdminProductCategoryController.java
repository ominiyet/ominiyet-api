package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.ProductCategoryRequest;
import com.ominiyet.system.dto.response.content.ProductCategoryResponse;
import com.ominiyet.system.service.content.ProductCategoryService;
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
@RequestMapping("/api/v1/admin/product-categories")
@RequiredArgsConstructor
@Slf4j
public class AdminProductCategoryController {

    private final ProductCategoryService productCategoryService;

    /**
     * Get all categories for Admin console.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<List<ProductCategoryResponse>>> getAllCategories() {
        List<ProductCategoryResponse> categories = productCategoryService.getAllCategories();
        return ResponseEntity.ok(ApiResponse.ok("All product categories retrieved successfully.", categories));
    }

    /**
     * Get category by ID.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductCategoryResponse>> getCategoryById(@PathVariable UUID id) {
        ProductCategoryResponse response = productCategoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.ok("Product category retrieved successfully.", response));
    }

    /**
     * Create a new category.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductCategoryResponse>> createCategory(
            @Valid @RequestBody ProductCategoryRequest request) {
        log.info("Admin creating product category: {}", request.getName());
        ProductCategoryResponse response = productCategoryService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created("Product category created successfully.", response));
    }

    /**
     * Update an existing category.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductCategoryResponse>> updateCategory(
            @PathVariable UUID id,
            @Valid @RequestBody ProductCategoryRequest request) {
        log.info("Admin updating product category ID {}: {}", id, request.getName());
        ProductCategoryResponse response = productCategoryService.updateCategory(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Product category updated successfully.", response));
    }

    /**
     * Delete category by ID.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable UUID id) {
        log.info("Admin deleting product category ID: {}", id);
        productCategoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.ok("Product category deleted successfully.", null));
    }

    /**
     * Toggle active status.
     */
    @PatchMapping("/{id}/toggle-active")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductCategoryResponse>> toggleActive(@PathVariable UUID id) {
        ProductCategoryResponse response = productCategoryService.toggleActive(id);
        return ResponseEntity.ok(ApiResponse.ok(
                "Product category status changed to " + (response.isActive() ? "Active" : "Inactive"),
                response
        ));
    }

    /**
     * Reorder product categories.
     */
    @PutMapping("/reorder")
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> reorderCategories(@RequestBody List<UUID> orderedIds) {
        productCategoryService.reorderCategories(orderedIds);
        return ResponseEntity.ok(ApiResponse.ok("Product categories reordered successfully.", null));
    }
}
