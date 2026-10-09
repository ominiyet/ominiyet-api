package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TourPackageRepository extends JpaRepository<TourPackage, UUID> {

    List<TourPackage> findAllByOrderByDisplayOrderAsc();

    List<TourPackage> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    List<TourPackage> findAllByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(String category);

    Optional<TourPackage> findBySlug(String slug);
}
