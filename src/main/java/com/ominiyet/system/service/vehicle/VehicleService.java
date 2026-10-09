package com.ominiyet.system.service.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleResponse;

import java.util.List;
import java.util.UUID;

public interface VehicleService {

    List<VehicleResponse> getPublicActiveVehicles();

    List<VehicleResponse> getAllVehicles();

    VehicleResponse getVehicleById(UUID id);

    VehicleResponse getVehicleBySlug(String slug);

    VehicleResponse createVehicle(VehicleRequest request);

    VehicleResponse updateVehicle(UUID id, VehicleRequest request);

    void deleteVehicle(UUID id);

    VehicleResponse toggleActive(UUID id);

    void reorderVehicles(List<UUID> orderedIds);
}
