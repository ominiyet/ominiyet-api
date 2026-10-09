package com.ominiyet.system.repository.content;

import com.ominiyet.system.entity.content.MonthSeason;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MonthSeasonRepository extends JpaRepository<MonthSeason, UUID> {

    List<MonthSeason> findAllByOrderByDisplayOrderAsc();

    List<MonthSeason> findAllByIsActiveTrueOrderByDisplayOrderAsc();

    Optional<MonthSeason> findByMonthCode(String monthCode);
}
