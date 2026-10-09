package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.UnmissableSpot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UnmissableSpotRepository extends JpaRepository<UnmissableSpot, UUID> {

    List<UnmissableSpot> findAllByOrderByDisplayOrderAsc();

    List<UnmissableSpot> findAllByIsActiveTrueOrderByDisplayOrderAsc();
}
