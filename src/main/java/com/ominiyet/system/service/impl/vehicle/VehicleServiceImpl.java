package com.ominiyet.system.service.impl.vehicle;

import com.ominiyet.system.dto.request.vehicle.VehicleRequest;
import com.ominiyet.system.dto.response.vehicle.VehicleResponse;
import com.ominiyet.system.entity.vehicle.Vehicle;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.vehicle.VehicleRepository;
import com.ominiyet.system.service.vehicle.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getPublicActiveVehicles() {
        return vehicleRepository.findByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found with ID: " + id));
        return mapToResponse(vehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleBySlug(String slug) {
        Vehicle vehicle = vehicleRepository.findBySlug(slug)
                .or(() -> {
                    try {
                        return vehicleRepository.findById(UUID.fromString(slug));
                    } catch (IllegalArgumentException e) {
                        return Optional.empty();
                    }
                })
                .orElseThrow(() -> new NotFoundException("Vehicle not found with slug or ID: " + slug));
        return mapToResponse(vehicle);
    }


    @Override
    public VehicleResponse createVehicle(VehicleRequest request) {
        String slug = generateUniqueSlug(request.getSlug(), request.getName());

        int nextOrder = request.getDisplayOrder() != null
                ? request.getDisplayOrder()
                : (int) vehicleRepository.count() + 1;

        Vehicle vehicle = Vehicle.builder()
                .slug(slug)
                .category(request.getCategory())
                .name(request.getName())
                .model(request.getModel())
                .imageUrl(request.getImageUrl())
                .passengers(request.getPassengers())
                .luggage(request.getLuggage())
                .ratePerDay(request.getRatePerDay())
                .badge(request.getBadge())
                .description(request.getDescription())
                .specs(request.getSpecs())
                .features(request.getFeatures())
                .notAllowedThings(request.getNotAllowedThings())
                .galleryImages(request.getGalleryImages())
                .videoUrl(request.getVideoUrl())
                .recommendedFor(request.getRecommendedFor())
                .displayOrder(nextOrder)
                .isActive(request.getIsActive() == null || request.getIsActive())
                .build();

        Vehicle saved = vehicleRepository.save(vehicle);
        log.info("Created vehicle: {} ({})", saved.getName(), saved.getId());
        return mapToResponse(saved);
    }

    @Override
    public VehicleResponse updateVehicle(UUID id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank() && !request.getSlug().equalsIgnoreCase(vehicle.getSlug())) {
            vehicle.setSlug(generateUniqueSlug(request.getSlug(), request.getName()));
        }

        vehicle.setCategory(request.getCategory());
        vehicle.setName(request.getName());
        vehicle.setModel(request.getModel());
        vehicle.setImageUrl(request.getImageUrl());
        vehicle.setPassengers(request.getPassengers());
        vehicle.setLuggage(request.getLuggage());
        vehicle.setRatePerDay(request.getRatePerDay());
        vehicle.setBadge(request.getBadge());
        vehicle.setDescription(request.getDescription());
        vehicle.setSpecs(request.getSpecs());
        vehicle.setFeatures(request.getFeatures());
        vehicle.setNotAllowedThings(request.getNotAllowedThings());
        vehicle.setGalleryImages(request.getGalleryImages());
        vehicle.setVideoUrl(request.getVideoUrl());
        vehicle.setRecommendedFor(request.getRecommendedFor());

        if (request.getDisplayOrder() != null) {
            vehicle.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            vehicle.setActive(request.getIsActive());
        }

        Vehicle updated = vehicleRepository.save(vehicle);
        log.info("Updated vehicle ID {}: {}", id, updated.getName());
        return mapToResponse(updated);
    }

    @Override
    public void deleteVehicle(UUID id) {
        if (!vehicleRepository.existsById(id)) {
            throw new NotFoundException("Vehicle not found with ID: " + id);
        }
        vehicleRepository.deleteById(id);
        log.info("Deleted vehicle ID: {}", id);
    }

    @Override
    public VehicleResponse toggleActive(UUID id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle not found with ID: " + id));
        vehicle.setActive(!vehicle.isActive());
        Vehicle updated = vehicleRepository.save(vehicle);
        log.info("Toggled active status for vehicle ID {}: {}", id, updated.isActive());
        return mapToResponse(updated);
    }

    @Override
    public void reorderVehicles(List<UUID> orderedIds) {
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int newOrder = i + 1;
            vehicleRepository.findById(id).ifPresent(v -> {
                v.setDisplayOrder(newOrder);
                vehicleRepository.save(v);
            });
        }
    }

    private VehicleResponse mapToResponse(Vehicle v) {
        List<String> specList = (v.getSpecs() != null && !v.getSpecs().isBlank())
                ? Arrays.stream(v.getSpecs().split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> featureList = (v.getFeatures() != null && !v.getFeatures().isBlank())
                ? Arrays.stream(v.getFeatures().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> notAllowedList = (v.getNotAllowedThings() != null && !v.getNotAllowedThings().isBlank())
                ? Arrays.stream(v.getNotAllowedThings().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> galleryImageList = (v.getGalleryImages() != null && !v.getGalleryImages().isBlank())
                ? Arrays.stream(v.getGalleryImages().split("[,\\n]"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toList())
                : Collections.emptyList();

        return VehicleResponse.builder()
                .id(v.getId())
                .slug(v.getSlug())
                .category(v.getCategory())
                .name(v.getName())
                .model(v.getModel())
                .imageUrl(v.getImageUrl())
                .passengers(v.getPassengers())
                .luggage(v.getLuggage())
                .ratePerDay(v.getRatePerDay())
                .badge(v.getBadge())
                .description(v.getDescription())
                .specs(v.getSpecs())
                .specList(specList)
                .features(v.getFeatures())
                .featureList(featureList)
                .notAllowedThings(v.getNotAllowedThings())
                .notAllowedList(notAllowedList)
                .galleryImages(v.getGalleryImages())
                .galleryImageList(galleryImageList)
                .videoUrl(v.getVideoUrl())
                .recommendedFor(v.getRecommendedFor())
                .displayOrder(v.getDisplayOrder())
                .isActive(v.isActive())
                .createdAt(v.getCreatedAt())
                .updatedAt(v.getUpdatedAt())
                .build();
    }

    private String generateUniqueSlug(String customSlug, String name) {
        String base = (customSlug != null && !customSlug.isBlank())
                ? slugify(customSlug)
                : slugify(name);

        String candidate = base;
        int count = 1;
        while (vehicleRepository.existsBySlug(candidate)) {
            candidate = base + "-" + (++count);
        }
        return candidate;
    }

    private String slugify(String input) {
        if (input == null) return "vehicle";
        return input.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }
}
