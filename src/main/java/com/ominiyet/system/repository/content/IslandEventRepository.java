package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.IslandEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IslandEventRepository extends JpaRepository<IslandEvent, UUID> {

    List<IslandEvent> findAllByOrderByDisplayOrderAsc();

    List<IslandEvent> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    Optional<IslandEvent> findBySlug(String slug);
}
