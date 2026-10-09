package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.WhyOminiyetFeature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WhyOminiyetFeatureRepository extends JpaRepository<WhyOminiyetFeature, UUID> {

    List<WhyOminiyetFeature> findAllByOrderByDisplayOrderAsc();

    List<WhyOminiyetFeature> findByIsActiveTrueOrderByDisplayOrderAsc();
}
