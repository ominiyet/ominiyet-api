package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.ProductCategoryRequest;
import com.ominiyet.system.dto.response.content.ProductCategoryResponse;
import com.ominiyet.system.entity.content.ProductCategory;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.ProductCategoryRepository;
import com.ominiyet.system.service.content.ProductCategoryService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository productCategoryRepository;


    @Override
    @Transactional(readOnly = true)
    public List<ProductCategoryResponse> getActiveCategories() {
        return productCategoryRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(ProductCategoryResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductCategoryResponse> getAllCategories() {
        return productCategoryRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(ProductCategoryResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductCategoryResponse getCategoryById(UUID id) {
        ProductCategory category = productCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product category not found with ID: " + id));
        return ProductCategoryResponse.fromEntity(category);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductCategoryResponse getCategoryBySlug(String slug) {
        ProductCategory category = productCategoryRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Product category not found with slug: " + slug));
        return ProductCategoryResponse.fromEntity(category);
    }

    @Override
    @Transactional
    public ProductCategoryResponse createCategory(ProductCategoryRequest request) {
        String slug = generateSlug(request.getSlug(), request.getName());

        if (productCategoryRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Integer displayOrder = request.getDisplayOrder();
        if (displayOrder == null) {
            displayOrder = (int) (productCategoryRepository.count() + 1);
        }

        ProductCategory category = ProductCategory.builder()
                .slug(slug)
                .name(request.getName().trim())
                .description(request.getDescription())
                .icon(request.getIcon())
                .displayOrder(displayOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        ProductCategory saved = productCategoryRepository.save(category);
        log.info("Created ProductCategory '{}' with ID {}", saved.getName(), saved.getId());
        return ProductCategoryResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public ProductCategoryResponse updateCategory(UUID id, ProductCategoryRequest request) {
        ProductCategory category = productCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product category not found with ID: " + id));

        String slug = generateSlug(request.getSlug(), request.getName());
        if (productCategoryRepository.existsBySlugAndIdNot(slug, id)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        category.setSlug(slug);
        category.setName(request.getName().trim());
        category.setDescription(request.getDescription());
        category.setIcon(request.getIcon());
        if (request.getDisplayOrder() != null) {
            category.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            category.setActive(request.getIsActive());
        }

        ProductCategory updated = productCategoryRepository.save(category);
        log.info("Updated ProductCategory '{}' with ID {}", updated.getName(), updated.getId());
        return ProductCategoryResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteCategory(UUID id) {
        if (!productCategoryRepository.existsById(id)) {
            throw new NotFoundException("Product category not found with ID: " + id);
        }
        productCategoryRepository.deleteById(id);
        log.info("Deleted ProductCategory with ID {}", id);
    }

    @Override
    @Transactional
    public ProductCategoryResponse toggleActive(UUID id) {
        ProductCategory category = productCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product category not found with ID: " + id));
        category.setActive(!category.isActive());
        ProductCategory saved = productCategoryRepository.save(category);
        log.info("Toggled ProductCategory '{}' active status to {}", saved.getName(), saved.isActive());
        return ProductCategoryResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderCategories(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int order = i + 1;
            productCategoryRepository.findById(id).ifPresent(cat -> {
                cat.setDisplayOrder(order);
                productCategoryRepository.save(cat);
            });
        }
        log.info("Reordered {} product categories", orderedIds.size());
    }

    private String generateSlug(String userSlug, String name) {
        String base = (userSlug != null && !userSlug.isBlank()) ? userSlug : name;
        if (base == null || base.isBlank()) {
            return "cat-" + UUID.randomUUID().toString().substring(0, 8);
        }
        return base.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-");
    }
}
