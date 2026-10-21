package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.KidActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface KidActivityRepository extends JpaRepository<KidActivity, UUID> {

    List<KidActivity> findAllByOrderByDisplayOrderAsc();

    List<KidActivity> findByActiveTrueOrderByDisplayOrderAsc();

    Optional<KidActivity> findBySlug(String slug);

    boolean existsBySlug(String slug);
}
