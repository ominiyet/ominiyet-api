package com.ominiyet.system.service.vehicle;

import com.ominiyet.system.dto.request.vehicle.AirportTransferRequest;
import com.ominiyet.system.dto.response.vehicle.AirportTransferResponse;

import java.util.List;
import java.util.UUID;

public interface AirportTransferService {

    List<AirportTransferResponse> getPublicActiveTransfers();

    List<AirportTransferResponse> getAllTransfers();

    AirportTransferResponse getTransferById(UUID id);

    AirportTransferResponse createTransfer(AirportTransferRequest request);

    AirportTransferResponse updateTransfer(UUID id, AirportTransferRequest request);

    void deleteTransfer(UUID id);

    AirportTransferResponse toggleActive(UUID id);

    void reorderTransfers(List<UUID> orderedIds);
}
