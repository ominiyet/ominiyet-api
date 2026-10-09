package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.HeroSlide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HeroSlideRepository extends JpaRepository<HeroSlide, UUID> {

    List<HeroSlide> findAllByOrderByDisplayOrderAsc();

    List<HeroSlide> findByIsActiveTrueOrderByDisplayOrderAsc();
}
