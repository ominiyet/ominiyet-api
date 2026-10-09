package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.WhyOminiyetSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface WhyOminiyetSectionRepository extends JpaRepository<WhyOminiyetSection, UUID> {
}
