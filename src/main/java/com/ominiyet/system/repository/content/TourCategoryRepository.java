package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.TourCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TourCategoryRepository extends JpaRepository<TourCategory, UUID> {

    List<TourCategory> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    List<TourCategory> findAllByOrderByDisplayOrderAsc();

    Optional<TourCategory> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
