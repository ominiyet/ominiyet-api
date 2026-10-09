package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.Experience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ExperienceRepository extends JpaRepository<Experience, UUID> {

    List<Experience> findAllByOrderByDisplayOrderAsc();

    List<Experience> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    Optional<Experience> findBySlug(String slug);
}
