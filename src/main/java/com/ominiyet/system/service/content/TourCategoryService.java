package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.TourCategoryRequest;
import com.ominiyet.system.dto.response.content.TourCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface TourCategoryService {

    List<TourCategoryResponse> getActiveCategories();

    List<TourCategoryResponse> getAllCategories();

    TourCategoryResponse getCategoryById(UUID id);

    TourCategoryResponse getCategoryBySlug(String slug);

    TourCategoryResponse createCategory(TourCategoryRequest request);

    TourCategoryResponse updateCategory(UUID id, TourCategoryRequest request);

    void deleteCategory(UUID id);

    TourCategoryResponse toggleActive(UUID id);

    void reorderCategories(List<UUID> orderedIds);
}
