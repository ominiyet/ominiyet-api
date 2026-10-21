package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.ProductRequest;
import com.ominiyet.system.dto.response.content.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    List<ProductResponse> getActiveProducts();

    List<ProductResponse> getAllProducts();

    List<ProductResponse> getActiveProductsByCategory(String categorySlug);

    ProductResponse getProductById(UUID id);

    ProductResponse getProductBySlug(String slug);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(UUID id, ProductRequest request);

    void deleteProduct(UUID id);

    ProductResponse toggleActive(UUID id);

    void reorderProducts(List<UUID> orderedIds);
}
