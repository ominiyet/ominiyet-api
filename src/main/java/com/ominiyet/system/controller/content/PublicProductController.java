package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.ProductResponse;
import com.ominiyet.system.service.content.ProductService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/public/products")
@RequiredArgsConstructor
@Slf4j
public class PublicProductController {

    private final ProductService productService;

    /**
     * Get all active products sorted by display order, optionally filtered by categorySlug.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getActiveProducts(
            @RequestParam(required = false) String category) {
        List<ProductResponse> products;
        if (category != null && !category.isBlank() && !category.equalsIgnoreCase("all")) {
            products = productService.getActiveProductsByCategory(category);
        } else {
            products = productService.getActiveProducts();
        }
        return ResponseEntity.ok(ApiResponse.ok("Active products retrieved successfully.", products));
    }

    /**
     * Get product by ID or slug.
     */
    @GetMapping("/{idOrSlug}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable String idOrSlug) {
        ProductResponse response;
        try {
            UUID id = UUID.fromString(idOrSlug);
            response = productService.getProductById(id);
        } catch (IllegalArgumentException e) {
            response = productService.getProductBySlug(idOrSlug);
        }
        return ResponseEntity.ok(ApiResponse.ok("Product retrieved successfully.", response));
    }
}
