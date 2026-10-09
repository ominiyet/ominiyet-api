package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.RegionGuide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegionGuideRepository extends JpaRepository<RegionGuide, UUID> {

    List<RegionGuide> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    List<RegionGuide> findAllByOrderByDisplayOrderAsc();

    Optional<RegionGuide> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
