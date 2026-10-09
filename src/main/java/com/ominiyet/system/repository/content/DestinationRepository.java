package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, UUID> {

    List<Destination> findAllByOrderByDisplayOrderAsc();

    List<Destination> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    Optional<Destination> findBySlug(String slug);

    Optional<Destination> findBySlugAndIsActiveTrue(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
