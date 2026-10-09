package com.ominiyet.system.repository.vehicle;

import com.ominiyet.system.entity.vehicle.VehicleBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleBookingRepository extends JpaRepository<VehicleBooking, UUID> {

    List<VehicleBooking> findAllByOrderByCreatedAtDesc();

    List<VehicleBooking> findByStatusOrderByCreatedAtDesc(String status);

    Optional<VehicleBooking> findByBookingRef(String bookingRef);

    long countByStatus(String status);
}
