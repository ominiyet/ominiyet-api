package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.GalleryBatchCreateRequest;
import com.ominiyet.system.dto.request.content.GalleryImageRequest;
import com.ominiyet.system.dto.response.content.GalleryImageResponse;
import com.ominiyet.system.dto.response.content.GalleryPageResponse;
import com.ominiyet.system.entity.content.GalleryImage;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.GalleryImageRepository;
import com.ominiyet.system.service.content.GalleryImageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class GalleryImageServiceImpl implements GalleryImageService {

    private final GalleryImageRepository galleryImageRepository;

    @Override
    @Transactional(readOnly = true)
    public GalleryPageResponse getActiveImages(int page, int size) {
        int safePage = Math.max(0, page);
        int safeSize = (size <= 0 || size > 100) ? 20 : size;

        Page<GalleryImage> pagedResult = galleryImageRepository
                .findByIsActiveTrueOrderByDisplayOrderAscCreatedAtDesc(PageRequest.of(safePage, safeSize));

        List<GalleryImageResponse> items = pagedResult.getContent().stream()
                .map(GalleryImageResponse::fromEntity)
                .toList();

        return GalleryPageResponse.builder()
                .items(items)
                .page(safePage)
                .size(safeSize)
                .totalElements(pagedResult.getTotalElements())
                .totalPages(pagedResult.getTotalPages())
                .hasMore(pagedResult.hasNext())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<GalleryImageResponse> getAllImages() {
        return galleryImageRepository.findAllByOrderByDisplayOrderAscCreatedAtDesc().stream()
                .map(GalleryImageResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GalleryImageResponse getImageById(UUID id) {
        GalleryImage image = galleryImageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gallery image not found with ID: " + id));
        return GalleryImageResponse.fromEntity(image);
    }

    @Override
    @Transactional
    public GalleryImageResponse createImage(GalleryImageRequest request) {
        GalleryImage image = GalleryImage.builder()
                .imageUrl(request.getImageUrl())
                .title(request.getTitle())
                .category(request.getCategory() != null ? request.getCategory() : "Villa")
                .displayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        GalleryImage saved = galleryImageRepository.save(image);
        log.info("Created gallery image ID: {}", saved.getId());
        return GalleryImageResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public List<GalleryImageResponse> createBatchImages(GalleryBatchCreateRequest request) {
        List<GalleryImage> toSave = new ArrayList<>();
        int baseOrder = 0;

        for (String url : request.getImageUrls()) {
            if (url == null || url.trim().isEmpty()) continue;
            toSave.add(GalleryImage.builder()
                    .imageUrl(url.trim())
                    .title(request.getTitle())
                    .category(request.getCategory() != null ? request.getCategory() : "Villa")
                    .displayOrder(baseOrder++)
                    .isActive(true)
                    .build());
        }

        List<GalleryImage> saved = galleryImageRepository.saveAll(toSave);
        log.info("Saved batch of {} gallery images.", saved.size());
        return saved.stream().map(GalleryImageResponse::fromEntity).toList();
    }

    @Override
    @Transactional
    public GalleryImageResponse updateImage(UUID id, GalleryImageRequest request) {
        GalleryImage image = galleryImageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gallery image not found with ID: " + id));

        if (request.getImageUrl() != null && !request.getImageUrl().isBlank()) {
            image.setImageUrl(request.getImageUrl());
        }
        image.setTitle(request.getTitle());
        if (request.getCategory() != null) {
            image.setCategory(request.getCategory());
        }
        if (request.getDisplayOrder() != null) {
            image.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            image.setActive(request.getIsActive());
        }

        GalleryImage updated = galleryImageRepository.save(image);
        log.info("Updated gallery image ID: {}", updated.getId());
        return GalleryImageResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteImage(UUID id) {
        if (!galleryImageRepository.existsById(id)) {
            throw new NotFoundException("Gallery image not found with ID: " + id);
        }
        galleryImageRepository.deleteById(id);
        log.info("Deleted gallery image ID: {}", id);
    }

    @Override
    @Transactional
    public GalleryImageResponse toggleActive(UUID id) {
        GalleryImage image = galleryImageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Gallery image not found with ID: " + id));

        image.setActive(!image.isActive());
        GalleryImage updated = galleryImageRepository.save(image);
        log.info("Toggled gallery image ID {} active state to: {}", id, updated.isActive());
        return GalleryImageResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void reorderImages(List<UUID> imageIds) {
        if (imageIds == null || imageIds.isEmpty()) return;
        for (int i = 0; i < imageIds.size(); i++) {
            UUID id = imageIds.get(i);
            final int order = i + 1;
            galleryImageRepository.findById(id).ifPresent(img -> {
                img.setDisplayOrder(order);
                galleryImageRepository.save(img);
            });
        }
        log.info("Reordered {} gallery images.", imageIds.size());
    }
}
