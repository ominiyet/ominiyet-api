package com.ominiyet.system.service.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleBookingRequest;
import com.ominiyet.system.dto.request.vehicle.VehicleBookingStatusRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleBookingResponse;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface VehicleBookingService {

    VehicleBookingResponse createPublicBooking(VehicleBookingRequest request);

    List<VehicleBookingResponse> getAllBookings(String status);

    VehicleBookingResponse getBookingById(UUID id);

    VehicleBookingResponse getBookingByRef(String bookingRef);

    VehicleBookingResponse updateBookingStatus(UUID id, VehicleBookingStatusRequest request);

    void deleteBooking(UUID id);

    Map<String, Object> getBookingStats();
}
