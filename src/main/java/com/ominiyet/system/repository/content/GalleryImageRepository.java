package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.GalleryImage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GalleryImageRepository extends JpaRepository<GalleryImage, UUID> {

    Page<GalleryImage> findByIsActiveTrueOrderByDisplayOrderAscCreatedAtDesc(Pageable pageable);

    List<GalleryImage> findAllByOrderByDisplayOrderAscCreatedAtDesc();
}
