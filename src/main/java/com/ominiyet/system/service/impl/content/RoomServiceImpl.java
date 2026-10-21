package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.RoomRequest;
import com.ominiyet.system.dto.response.content.RoomResponse;
import com.ominiyet.system.entity.content.Room;
import com.ominiyet.system.exceptions.ConflictException;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.RoomRepository;
import com.ominiyet.system.service.content.RoomService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    private static final Pattern NONLATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");



    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getActiveRooms() {
        return roomRepository.findAllByActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(RoomResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(RoomResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getRoomById(UUID id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with ID: " + id));
        return RoomResponse.fromEntity(room);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomResponse getRoomBySlug(String slug) {
        Room room = roomRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Room not found with slug: " + slug));
        return RoomResponse.fromEntity(room);
    }

    @Override
    @Transactional
    public RoomResponse createRoom(RoomRequest request) {
        String slug = generateSlug(request.getSlug(), request.getTitle());

        if (roomRepository.existsBySlug(slug)) {
            slug = slug + "-" + UUID.randomUUID().toString().substring(0, 6);
        }

        Integer displayOrder = request.getDisplayOrder();
        if (displayOrder == null) {
            displayOrder = (int) (roomRepository.count() + 1);
        }

        Room room = Room.builder()
                .title(request.getTitle())
                .slug(slug)
                .subTitle(request.getSubTitle())
                .roomType(request.getRoomType() != null && !request.getRoomType().isBlank() ? request.getRoomType() : "Suite")
                .price(request.getPrice() != null ? request.getPrice() : "$150")
                .period(request.getPeriod() != null ? request.getPeriod() : "per night")
                .guests(request.getGuests() != null ? request.getGuests() : "2 Adults")
                .maxAdults(request.getMaxAdults() != null ? request.getMaxAdults() : 2)
                .maxChildren(request.getMaxChildren() != null ? request.getMaxChildren() : 1)
                .size(request.getSize() != null ? request.getSize() : "50 m²")
                .bedConfiguration(request.getBedConfiguration() != null ? request.getBedConfiguration() : "1 King Bed")
                .primaryImage(request.getPrimaryImage())
                .galleryImages(request.getGalleryImages())
                .videoUrl(request.getVideoUrl())
                .features(request.getFeatures())
                .notAllowedThings(request.getNotAllowedThings())
                .overview(request.getOverview())
                .displayOrder(displayOrder)
                .active(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        Room saved = roomRepository.save(room);
        log.info("Created new room: {} with slug: {}", saved.getTitle(), saved.getSlug());
        return RoomResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public RoomResponse updateRoom(UUID id, RoomRequest request) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with ID: " + id));

        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = generateSlug(null, request.getTitle());
        } else {
            slug = toSlug(slug);
        }

        if (roomRepository.existsBySlugAndIdNot(slug, id)) {
            throw new ConflictException("Slug is already in use by another room: " + slug);
        }

        room.setTitle(request.getTitle());
        room.setSlug(slug);
        room.setSubTitle(request.getSubTitle());
        if (request.getRoomType() != null) room.setRoomType(request.getRoomType());
        if (request.getPrice() != null) room.setPrice(request.getPrice());
        if (request.getPeriod() != null) room.setPeriod(request.getPeriod());
        if (request.getGuests() != null) room.setGuests(request.getGuests());
        if (request.getMaxAdults() != null) room.setMaxAdults(request.getMaxAdults());
        if (request.getMaxChildren() != null) room.setMaxChildren(request.getMaxChildren());
        if (request.getSize() != null) room.setSize(request.getSize());
        if (request.getBedConfiguration() != null) room.setBedConfiguration(request.getBedConfiguration());
        if (request.getPrimaryImage() != null) room.setPrimaryImage(request.getPrimaryImage());
        room.setGalleryImages(request.getGalleryImages());
        room.setVideoUrl(request.getVideoUrl());
        room.setFeatures(request.getFeatures());
        room.setNotAllowedThings(request.getNotAllowedThings());
        room.setOverview(request.getOverview());
        if (request.getDisplayOrder() != null) room.setDisplayOrder(request.getDisplayOrder());
        if (request.getIsActive() != null) room.setActive(request.getIsActive());

        Room updated = roomRepository.save(room);
        log.info("Updated room: {} (ID: {})", updated.getTitle(), id);
        return RoomResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteRoom(UUID id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with ID: " + id));
        roomRepository.delete(room);
        log.info("Deleted room: {} (ID: {})", room.getTitle(), id);
    }

    @Override
    @Transactional
    public RoomResponse toggleActive(UUID id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Room not found with ID: " + id));
        room.setActive(!room.isActive());
        Room updated = roomRepository.save(room);
        log.info("Toggled active status for room: {} -> {}", updated.getTitle(), updated.isActive());
        return RoomResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void reorderRooms(List<UUID> orderedIds) {
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            final int order = i + 1;
            roomRepository.findById(id).ifPresent(r -> {
                r.setDisplayOrder(order);
                roomRepository.save(r);
            });
        }
    }

    private String generateSlug(String customSlug, String title) {
        if (customSlug != null && !customSlug.isBlank()) {
            return toSlug(customSlug);
        }
        return toSlug(title);
    }

    private String toSlug(String input) {
        if (input == null) return "";
        String nowhitespace = WHITESPACE.matcher(input.trim()).replaceAll("-");
        String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD);
        String slug = NONLATIN.matcher(normalized).replaceAll("");
        return slug.toLowerCase(Locale.ENGLISH).replaceAll("-{2,}", "-").replaceAll("^-|-$", "");
    }
}
