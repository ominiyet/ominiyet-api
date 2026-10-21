package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoomRepository extends JpaRepository<Room, UUID> {

    List<Room> findAllByActiveTrueOrderByDisplayOrderAsc();

    List<Room> findAllByOrderByDisplayOrderAsc();

    Optional<Room> findBySlug(String slug);

    Optional<Room> findBySlugAndActiveTrue(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, UUID id);
}
