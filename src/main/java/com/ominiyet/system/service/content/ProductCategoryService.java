package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.ProductCategoryRequest;
import com.ominiyet.system.dto.response.content.ProductCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface ProductCategoryService {

    List<ProductCategoryResponse> getActiveCategories();

    List<ProductCategoryResponse> getAllCategories();

    ProductCategoryResponse getCategoryById(UUID id);

    ProductCategoryResponse getCategoryBySlug(String slug);

    ProductCategoryResponse createCategory(ProductCategoryRequest request);

    ProductCategoryResponse updateCategory(UUID id, ProductCategoryRequest request);

    void deleteCategory(UUID id);

    ProductCategoryResponse toggleActive(UUID id);

    void reorderCategories(List<UUID> orderedIds);
}
