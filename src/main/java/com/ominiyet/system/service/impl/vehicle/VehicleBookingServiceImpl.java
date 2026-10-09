package com.ominiyet.system.service.impl.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleBookingRequest;
import com.ominiyet.system.dto.request.vehicle.VehicleBookingStatusRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleBookingResponse;
import com.ominiyet.system.entity.vehicle.VehicleBooking;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.vehicle.VehicleBookingRepository;
import com.ominiyet.system.service.vehicle.VehicleBookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VehicleBookingServiceImpl implements VehicleBookingService {

    private final VehicleBookingRepository vehicleBookingRepository;
    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public VehicleBookingResponse createPublicBooking(VehicleBookingRequest request) {
        String bookingRef = generateUniqueBookingRef();

        int days = request.getRentalDays() != null && request.getRentalDays() > 0
                ? request.getRentalDays()
                : 1;

        Double total = request.getEstimatedTotal();
        if (total == null && request.getRatePerDay() != null) {
            total = request.getRatePerDay() * days;
        }

        VehicleBooking booking = VehicleBooking.builder()
                .bookingRef(bookingRef)
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .country(request.getCountry())
                .serviceType(request.getServiceType() != null ? request.getServiceType() : "DAILY_RENTAL")
                .vehicleName(request.getVehicleName())
                .vehicleSlug(request.getVehicleSlug())
                .pickupLocation(request.getPickupLocation())
                .dropoffLocation(request.getDropoffLocation())
                .pickupDate(request.getPickupDate())
                .returnDate(request.getReturnDate())
                .rentalDays(days)
                .ratePerDay(request.getRatePerDay())
                .estimatedTotal(total)
                .passengersCount(request.getPassengersCount() != null ? request.getPassengersCount() : 2)
                .flightNumber(request.getFlightNumber())
                .withChauffeur(request.getWithChauffeur() == null || request.getWithChauffeur())
                .status("PENDING")
                .specialRequests(request.getSpecialRequests())
                .build();

        VehicleBooking saved = vehicleBookingRepository.save(booking);
        log.info("Created new vehicle booking inquiry: {} - Ref: {}", saved.getFullName(), saved.getBookingRef());
        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleBookingResponse> getAllBookings(String status) {
        List<VehicleBooking> list = (status != null && !status.isBlank() && !status.equalsIgnoreCase("ALL"))
                ? vehicleBookingRepository.findByStatusOrderByCreatedAtDesc(status.toUpperCase())
                : vehicleBookingRepository.findAllByOrderByCreatedAtDesc();

        return list.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleBookingResponse getBookingById(UUID id) {
        VehicleBooking booking = vehicleBookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle booking not found with ID: " + id));
        return mapToResponse(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleBookingResponse getBookingByRef(String bookingRef) {
        VehicleBooking booking = vehicleBookingRepository.findByBookingRef(bookingRef)
                .orElseThrow(() -> new NotFoundException("Vehicle booking not found with Ref: " + bookingRef));
        return mapToResponse(booking);
    }

    @Override
    public VehicleBookingResponse updateBookingStatus(UUID id, VehicleBookingStatusRequest request) {
        VehicleBooking booking = vehicleBookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle booking not found with ID: " + id));

        booking.setStatus(request.getStatus().toUpperCase());
        if (request.getAdminNotes() != null) {
            booking.setAdminNotes(request.getAdminNotes());
        }

        VehicleBooking updated = vehicleBookingRepository.save(booking);
        log.info("Updated booking ID {} status to: {}", id, updated.getStatus());
        return mapToResponse(updated);
    }

    @Override
    public void deleteBooking(UUID id) {
        if (!vehicleBookingRepository.existsById(id)) {
            throw new NotFoundException("Vehicle booking not found with ID: " + id);
        }
        vehicleBookingRepository.deleteById(id);
        log.info("Deleted vehicle booking ID: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> getBookingStats() {
        long total = vehicleBookingRepository.count();
        long pending = vehicleBookingRepository.countByStatus("PENDING");
        long confirmed = vehicleBookingRepository.countByStatus("CONFIRMED");
        long completed = vehicleBookingRepository.countByStatus("COMPLETED");
        long cancelled = vehicleBookingRepository.countByStatus("CANCELLED");

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBookings", total);
        stats.put("pendingBookings", pending);
        stats.put("confirmedBookings", confirmed);
        stats.put("completedBookings", completed);
        stats.put("cancelledBookings", cancelled);
        return stats;
    }

    private VehicleBookingResponse mapToResponse(VehicleBooking b) {
        return VehicleBookingResponse.builder()
                .id(b.getId())
                .bookingRef(b.getBookingRef())
                .fullName(b.getFullName())
                .email(b.getEmail())
                .phone(b.getPhone())
                .country(b.getCountry())
                .serviceType(b.getServiceType())
                .vehicleName(b.getVehicleName())
                .vehicleSlug(b.getVehicleSlug())
                .pickupLocation(b.getPickupLocation())
                .dropoffLocation(b.getDropoffLocation())
                .pickupDate(b.getPickupDate())
                .returnDate(b.getReturnDate())
                .rentalDays(b.getRentalDays())
                .ratePerDay(b.getRatePerDay())
                .estimatedTotal(b.getEstimatedTotal())
                .passengersCount(b.getPassengersCount())
                .flightNumber(b.getFlightNumber())
                .withChauffeur(b.isWithChauffeur())
                .status(b.getStatus())
                .specialRequests(b.getSpecialRequests())
                .adminNotes(b.getAdminNotes())
                .createdAt(b.getCreatedAt())
                .updatedAt(b.getUpdatedAt())
                .build();
    }

    private String generateUniqueBookingRef() {
        String ref;
        do {
            int num = 100000 + RANDOM.nextInt(900000);
            ref = "OMN-V-" + num;
        } while (vehicleBookingRepository.findByBookingRef(ref).isPresent());
        return ref;
    }
}
