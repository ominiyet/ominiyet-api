package com.ominiyet.system.repository.vehicle;

import com.ominiyet.system.entity.vehicle.AirportTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AirportTransferRepository extends JpaRepository<AirportTransfer, UUID> {

    List<AirportTransfer> findAllByOrderByDisplayOrderAsc();

    List<AirportTransfer> findByIsActiveTrueOrderByDisplayOrderAsc();
}
