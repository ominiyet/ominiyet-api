package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.WhySriLankaReason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface WhySriLankaRepository extends JpaRepository<WhySriLankaReason, UUID> {

    List<WhySriLankaReason> findAllByOrderByDisplayOrderAsc();

    List<WhySriLankaReason> findByIsActiveTrueOrderByDisplayOrderAsc();
}
