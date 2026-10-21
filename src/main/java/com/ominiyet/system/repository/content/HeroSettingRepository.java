package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.HeroSetting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface HeroSettingRepository extends JpaRepository<HeroSetting, UUID> {
    Optional<HeroSetting> findFirstByOrderByCreatedAtAsc();
}
