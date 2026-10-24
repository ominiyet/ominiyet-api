package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.GalleryBatchCreateRequest;
import com.ominiyet.system.dto.request.content.GalleryImageRequest;
import com.ominiyet.system.dto.response.content.GalleryImageResponse;
import com.ominiyet.system.dto.response.content.GalleryPageResponse;

import java.util.List;
import java.util.UUID;

public interface GalleryImageService {

    GalleryPageResponse getActiveImages(int page, int size);

    List<GalleryImageResponse> getAllImages();

    GalleryImageResponse getImageById(UUID id);

    GalleryImageResponse createImage(GalleryImageRequest request);

    List<GalleryImageResponse> createBatchImages(GalleryBatchCreateRequest request);

    GalleryImageResponse updateImage(UUID id, GalleryImageRequest request);

    void deleteImage(UUID id);

    GalleryImageResponse toggleActive(UUID id);

    void reorderImages(List<UUID> imageIds);
}
