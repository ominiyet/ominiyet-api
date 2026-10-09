package com.ominiyet.system.service.impl.vehicle;

import com.ominiyet.system.dto.request.vehicle.AirportTransferRequest;
import com.ominiyet.system.dto.response.vehicle.AirportTransferResponse;
import com.ominiyet.system.entity.vehicle.AirportTransfer;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.vehicle.AirportTransferRepository;
import com.ominiyet.system.service.vehicle.AirportTransferService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AirportTransferServiceImpl implements AirportTransferService {

    private final AirportTransferRepository airportTransferRepository;

    @Override
    @Transactional(readOnly = true)
    public List<AirportTransferResponse> getPublicActiveTransfers() {
        return airportTransferRepository.findByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AirportTransferResponse> getAllTransfers() {
        return airportTransferRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public AirportTransferResponse getTransferById(UUID id) {
        AirportTransfer transfer = airportTransferRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Airport transfer not found with ID: " + id));
        return mapToResponse(transfer);
    }

    @Override
    public AirportTransferResponse createTransfer(AirportTransferRequest request) {
        int nextOrder = request.getDisplayOrder() != null
                ? request.getDisplayOrder()
                : (int) airportTransferRepository.count() + 1;

        AirportTransfer transfer = AirportTransfer.builder()
                .destination(request.getDestination())
                .approxTime(request.getApproxTime())
                .sedanRate(request.getSedanRate())
                .vanRate(request.getVanRate())
                .displayOrder(nextOrder)
                .isActive(request.getIsActive() == null || request.getIsActive())
                .build();

        AirportTransfer saved = airportTransferRepository.save(transfer);
        log.info("Created airport transfer to: {} ({})", saved.getDestination(), saved.getId());
        return mapToResponse(saved);
    }

    @Override
    public AirportTransferResponse updateTransfer(UUID id, AirportTransferRequest request) {
        AirportTransfer transfer = airportTransferRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Airport transfer not found with ID: " + id));

        transfer.setDestination(request.getDestination());
        transfer.setApproxTime(request.getApproxTime());
        transfer.setSedanRate(request.getSedanRate());
        transfer.setVanRate(request.getVanRate());

        if (request.getDisplayOrder() != null) {
            transfer.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            transfer.setActive(request.getIsActive());
        }

        AirportTransfer updated = airportTransferRepository.save(transfer);
        log.info("Updated airport transfer ID {}: {}", id, updated.getDestination());
        return mapToResponse(updated);
    }

    @Override
    public void deleteTransfer(UUID id) {
        if (!airportTransferRepository.existsById(id)) {
            throw new NotFoundException("Airport transfer not found with ID: " + id);
        }
        airportTransferRepository.deleteById(id);
        log.info("Deleted airport transfer ID: {}", id);
    }

    @Override
    public AirportTransferResponse toggleActive(UUID id) {
        AirportTransfer transfer = airportTransferRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Airport transfer not found with ID: " + id));
        transfer.setActive(!transfer.isActive());
        AirportTransfer updated = airportTransferRepository.save(transfer);
        log.info("Toggled active status for transfer ID {}: {}", id, updated.isActive());
        return mapToResponse(updated);
    }

    @Override
    public void reorderTransfers(List<UUID> orderedIds) {
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            airportTransferRepository.findById(id).ifPresent(t -> {
                t.setDisplayOrder(newOrder);
                airportTransferRepository.save(t);
            });
        }
    }

    private AirportTransferResponse mapToResponse(AirportTransfer t) {
        return AirportTransferResponse.builder()
                .id(t.getId())
                .destination(t.getDestination())
                .approxTime(t.getApproxTime())
                .sedanRate(t.getSedanRate())
                .vanRate(t.getVanRate())
                .displayOrder(t.getDisplayOrder())
                .isActive(t.isActive())
                .createdAt(t.getCreatedAt())
                .updatedAt(t.getUpdatedAt())
                .build();
    }
}
