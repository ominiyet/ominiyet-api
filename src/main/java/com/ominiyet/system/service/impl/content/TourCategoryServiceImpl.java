package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.TourCategoryRequest;
import com.ominiyet.system.dto.response.content.TourCategoryResponse;
import com.ominiyet.system.entity.content.TourCategory;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.TourCategoryRepository;
import com.ominiyet.system.service.content.TourCategoryService;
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
public class TourCategoryServiceImpl implements TourCategoryService {

    private final TourCategoryRepository tourCategoryRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TourCategoryResponse> getActiveCategories() {
        return tourCategoryRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .filter(this::isNotOneDayCategory)
                .sorted(this::compareCategoryDurationAsc)
                .map(TourCategoryResponse::fromEntity)
                .collect(Collectors.toList());
    }

    private boolean isNotOneDayCategory(TourCategory cat) {
        if (cat == null) return false;
        String slug = cat.getSlug() != null ? cat.getSlug().toLowerCase().trim() : "";
        String name = cat.getName() != null ? cat.getName().toLowerCase().trim() : "";

        if ("1-day".equals(slug) || "1-day-tours".equals(slug) || "1-day-tour".equals(slug) || "1day".equals(slug) || "1day-tours".equals(slug)) {
            return false;
        }
        if (name.matches("^1\\s*day(\\s*tours?)?$")) {
            return false;
        }
        return true;
    }

    private int extractCategoryDays(TourCategory cat) {
        if (cat == null) return 999;
        String text = ((cat.getName() != null ? cat.getName() : "") + " "
                + (cat.getSlug() != null ? cat.getSlug() : "")).toLowerCase();

        java.util.regex.Matcher rangeMatcher = java.util.regex.Pattern.compile("(\\d+)\\s*-\\s*(\\d+)[\\s-]*(?:days?|nights?)").matcher(text);
        if (rangeMatcher.find()) {
            return Integer.parseInt(rangeMatcher.group(2));
        }

        java.util.regex.Matcher singleMatcher = java.util.regex.Pattern.compile("(\\d+)\\s*day").matcher(text);
        if (singleMatcher.find()) {
            return Integer.parseInt(singleMatcher.group(1));
        }

        return 0;
    }

    private int compareCategoryDurationAsc(TourCategory a, TourCategory b) {
        int daysA = extractCategoryDays(a);
        int daysB = extractCategoryDays(b);

        if (daysA > 0 && daysB > 0) {
            if (daysA != daysB) return Integer.compare(daysA, daysB);
            int orderA = a.getDisplayOrder() != null ? a.getDisplayOrder() : 999;
            int orderB = b.getDisplayOrder() != null ? b.getDisplayOrder() : 999;
            return Integer.compare(orderA, orderB);
        }

        if (daysA == 0 && daysB > 0) return -1;
        if (daysB == 0 && daysA > 0) return 1;

        int orderA = a.getDisplayOrder() != null ? a.getDisplayOrder() : 999;
        int orderB = b.getDisplayOrder() != null ? b.getDisplayOrder() : 999;
        return Integer.compare(orderA, orderB);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourCategoryResponse> getAllCategories() {
        return tourCategoryRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(TourCategoryResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TourCategoryResponse getCategoryById(UUID id) {
        TourCategory category = tourCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour category not found with ID: " + id));
        return TourCategoryResponse.fromEntity(category);
    }

    @Override
    @Transactional(readOnly = true)
    public TourCategoryResponse getCategoryBySlug(String slug) {
        TourCategory category = tourCategoryRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Tour category not found with slug: " + slug));
        return TourCategoryResponse.fromEntity(category);
    }

    @Override
    @Transactional
    public TourCategoryResponse createCategory(TourCategoryRequest request) {
        String slug = generateSlug(request.getSlug(), request.getName());

        if (tourCategoryRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Integer displayOrder = request.getDisplayOrder();
        if (displayOrder == null) {
            displayOrder = (int) (tourCategoryRepository.count() + 1);
        }

        TourCategory category = TourCategory.builder()
                .slug(slug)
                .name(request.getName().trim())
                .description(request.getDescription())
                .icon(request.getIcon())
                .displayOrder(displayOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        TourCategory saved = tourCategoryRepository.save(category);
        log.info("Created TourCategory '{}' with ID {}", saved.getName(), saved.getId());
        return TourCategoryResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public TourCategoryResponse updateCategory(UUID id, TourCategoryRequest request) {
        TourCategory category = tourCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour category not found with ID: " + id));

        String slug = generateSlug(request.getSlug(), request.getName());
        if (tourCategoryRepository.existsBySlugAndIdNot(slug, id)) {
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

        TourCategory updated = tourCategoryRepository.save(category);
        log.info("Updated TourCategory '{}' with ID {}", updated.getName(), updated.getId());
        return TourCategoryResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteCategory(UUID id) {
        if (!tourCategoryRepository.existsById(id)) {
            throw new NotFoundException("Tour category not found with ID: " + id);
        }
        tourCategoryRepository.deleteById(id);
        log.info("Deleted TourCategory with ID {}", id);
    }

    @Override
    @Transactional
    public TourCategoryResponse toggleActive(UUID id) {
        TourCategory category = tourCategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tour category not found with ID: " + id));
        category.setActive(!category.isActive());
        TourCategory saved = tourCategoryRepository.save(category);
        log.info("Toggled TourCategory '{}' active status to {}", saved.getName(), saved.isActive());
        return TourCategoryResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderCategories(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int order = i + 1;
            tourCategoryRepository.findById(id).ifPresent(cat -> {
                cat.setDisplayOrder(order);
                tourCategoryRepository.save(cat);
            });
        }
        log.info("Reordered {} tour categories", orderedIds.size());
    }

    private String generateSlug(String userSlug, String name) {
        String base = (userSlug != null && !userSlug.isBlank()) ? userSlug : name;
        if (base == null || base.isBlank()) {
            return "category-" + UUID.randomUUID().toString().substring(0, 8);
        }
        return base.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-");
    }
}
