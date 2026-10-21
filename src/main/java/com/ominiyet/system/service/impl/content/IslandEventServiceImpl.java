package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.IslandEventRequest;
import com.ominiyet.system.dto.response.content.IslandEventResponse;
import com.ominiyet.system.entity.content.IslandEvent;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.IslandEventRepository;
import com.ominiyet.system.service.content.IslandEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class IslandEventServiceImpl implements IslandEventService {

    private final IslandEventRepository islandEventRepository;


    @Override
    @Transactional(readOnly = true)
    public List<IslandEventResponse> getActiveEvents() {
        return islandEventRepository.findAllByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(IslandEventResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<IslandEventResponse> getAllEvents() {
        return islandEventRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(IslandEventResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public IslandEventResponse getEventById(UUID id) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional(readOnly = true)
    public IslandEventResponse getEventBySlug(String slug) {
        IslandEvent event = islandEventRepository.findBySlug(slug)
                .orElseThrow(() -> new NotFoundException("Event not found with slug: " + slug));
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public IslandEventResponse createEvent(IslandEventRequest request) {
        String slug = request.getSlug();
        if (slug == null || slug.isBlank()) {
            slug = request.getTitle().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        }

        int order = request.getDisplayOrder() != null ? request.getDisplayOrder() : 1;
        if (request.getDisplayOrder() == null) {
            List<IslandEvent> all = islandEventRepository.findAllByOrderByDisplayOrderAsc();
            if (!all.isEmpty()) {
                order = all.get(all.size() - 1).getDisplayOrder() + 1;
            }
        }

        IslandEvent event = IslandEvent.builder()
                .slug(slug)
                .title(request.getTitle().trim())
                .dateText(request.getDateText().trim())
                .eventDate(request.getEventDate())
                .endDate(request.getEndDate())
                .category(request.getCategory())
                .badgeText(request.getBadgeText())
                .icon(request.getIcon().trim())
                .description(request.getDescription().trim())
                .location(request.getLocation().trim())
                .imageUrl(request.getImageUrl())
                .youtubeVideoUrl(request.getYoutubeVideoUrl())
                .details(request.getDetails())
                .displayOrder(order)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();

        event = islandEventRepository.save(event);
        log.info("Created IslandEvent: {} (ID: {})", event.getTitle(), event.getId());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public IslandEventResponse updateEvent(UUID id, IslandEventRequest request) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));

        if (request.getSlug() != null && !request.getSlug().isBlank()) {
            event.setSlug(request.getSlug().trim());
        }
        event.setTitle(request.getTitle().trim());
        event.setDateText(request.getDateText().trim());
        event.setEventDate(request.getEventDate());
        event.setEndDate(request.getEndDate());
        event.setCategory(request.getCategory());
        event.setBadgeText(request.getBadgeText());
        event.setIcon(request.getIcon().trim());
        event.setDescription(request.getDescription().trim());
        event.setLocation(request.getLocation().trim());
        event.setImageUrl(request.getImageUrl());
        event.setYoutubeVideoUrl(request.getYoutubeVideoUrl());
        event.setDetails(request.getDetails());

        if (request.getDisplayOrder() != null) {
            event.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            event.setActive(request.getIsActive());
        }

        event = islandEventRepository.save(event);
        log.info("Updated IslandEvent: {} (ID: {})", event.getTitle(), event.getId());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public void deleteEvent(UUID id) {
        if (!islandEventRepository.existsById(id)) {
            throw new NotFoundException("Event not found with ID: " + id);
        }
        islandEventRepository.deleteById(id);
        log.info("Deleted IslandEvent with ID: {}", id);
    }

    @Override
    @Transactional
    public IslandEventResponse toggleActive(UUID id) {
        IslandEvent event = islandEventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found with ID: " + id));
        event.setActive(!event.isActive());
        event = islandEventRepository.save(event);
        log.info("Toggled IslandEvent visibility: {} to {}", event.getTitle(), event.isActive());
        return IslandEventResponse.fromEntity(event);
    }

    @Override
    @Transactional
    public void reorderEvents(List<UUID> ids) {
        for (int i = 0; i < ids.size(); i++) {
            UUID id = ids.get(i);
            int order = i + 1;
            islandEventRepository.findById(id).ifPresent(e -> {
                e.setDisplayOrder(order);
                islandEventRepository.save(e);
            });
        }
        log.info("Reordered {} events", ids.size());
    }

    @Override
    @Transactional
    public List<IslandEventResponse> syncSriLankaCalendar(int year) {
        if (year <= 0) {
            year = 2026;
        }
        log.info("Syncing Sri Lanka Calendar for year: {}", year);
        String url = "https://raw.githubusercontent.com/Dilshan-H/srilanka-holidays/main/json/" + year + ".json";

        try {
            java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofSeconds(10))
                    .build();
            java.net.http.HttpRequest httpRequest = java.net.http.HttpRequest.newBuilder()
                    .uri(java.net.URI.create(url))
                    .timeout(java.time.Duration.ofSeconds(15))
                    .GET()
                    .build();
            java.net.http.HttpResponse<String> response = client.send(httpRequest, java.net.http.HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
                com.fasterxml.jackson.databind.JsonNode root = mapper.readTree(response.body());
                if (root.isArray()) {
                    int order = islandEventRepository.findAllByOrderByDisplayOrderAsc().size() + 1;
                    for (com.fasterxml.jackson.databind.JsonNode node : root) {
                        String summary = node.has("summary") ? node.get("summary").asText() : "";
                        String start = node.has("start") ? node.get("start").asText() : null;
                        String end = node.has("end") ? node.get("end").asText() : null;

                        if (summary.isBlank() || start == null) continue;

                        java.time.LocalDate startDate = java.time.LocalDate.parse(start);
                        java.time.LocalDate endDateVal = end != null ? java.time.LocalDate.parse(end) : startDate;

                        boolean isPoya = summary.toLowerCase().contains("poya");
                        boolean isNewYear = summary.toLowerCase().contains("new year");
                        boolean isThaiPongal = summary.toLowerCase().contains("thai pongal");
                        boolean isSivarathri = summary.toLowerCase().contains("sivarathri");
                        boolean isEid = summary.toLowerCase().contains("id-ul");
                        boolean isVesak = summary.toLowerCase().contains("vesak");
                        boolean isPoson = summary.toLowerCase().contains("poson");
                        boolean isDeepavali = summary.toLowerCase().contains("deepavali");
                        boolean isChristmas = summary.toLowerCase().contains("christmas");
                        boolean isIndependence = summary.toLowerCase().contains("independence");

                        if (!isPoya && !isNewYear && !isThaiPongal && !isSivarathri && !isEid && !isDeepavali && !isChristmas && !isIndependence) {
                            continue;
                        }

                        String slug = slugify(summary + "-" + year);
                        IslandEvent existing = islandEventRepository.findBySlug(slug).orElse(null);

                        String category = isPoya ? "POYA" : (isIndependence ? "HOLIDAY" : "FESTIVAL");
                        String icon = isPoya ? "🌕" : (isNewYear ? "🎆" : (isThaiPongal ? "🌾" : (isSivarathri ? "🔱" : (isVesak ? "🏮" : (isDeepavali ? "🪔" : (isChristmas ? "🎄" : "🎉"))))));
                        String badge = isPoya ? "Poya Full Moon" : (isNewYear ? "National Holiday" : (isVesak ? "Vesak Festival" : (isDeepavali ? "Festival of Lights" : "Cultural Heritage")));
                        String location = isPoya ? "Island-wide · Temples" : "Island-wide";

                        String monthName = startDate.getMonth().name().charAt(0) + startDate.getMonth().name().substring(1).toLowerCase();
                        String dateText = monthName + " " + startDate.getDayOfMonth() + ", " + year;

                        String description;
                        String etiquette;
                        if (isPoya) {
                            description = summary + " is an auspicious full moon holiday in Sri Lanka. White-clad devotees visit Buddhist temples across the island for silent meditation, lotus flower offerings, and pirith chanting.";
                            etiquette = "Visitor Etiquette: Alcohol sales and meat butchering are strictly prohibited across Sri Lanka by law on all Poya days. Foreign tourists are warmly welcomed into temples. Please wear white clothing covering shoulders and knees, and remove footwear and headwear before entering sacred temple courtyards.";
                        } else if (isNewYear) {
                            description = "The island's grandest national cultural celebration marking the astronomical transition of the sun from Pisces to Aries. Celebrated with auspicious timings (nekath), boiling milk in earthen pots, kiribath, and festive village games.";
                            etiquette = "Visitor Guidance: Most government offices and local shops observe festive holidays. Visitors are warmly welcomed to taste traditional sweetmeats (kavum, kokis, athirasa) and join community celebration games.";
                        } else if (isVesak) {
                            description = "Sri Lanka's most radiant festival commemorating Buddha's Birth, Enlightenment, and Parinirvana. Whole cities transform into illuminated wonderlands of giant pandols (thorana), handmade lanterns, and free food stalls (dansal).";
                            etiquette = "Visitor Experience: Join the luminous Vesak walks along Colombo's Beira Lake and Bauddhaloka Mawatha. Free community food stalls (dansal) offering sweet tea, ice cream, and rice packets are open to all visitors with gracious warmth.";
                        } else if (isDeepavali) {
                            description = "The radiant Festival of Lights celebrated by Sri Lankan Hindus, symbolizing the triumph of divine light over darkness and wisdom over ignorance.";
                            etiquette = "Visitor Experience: Visit colorful kovils decorated with floral kolam designs and glowing clay oil lamps (diyas). Festive sweets like laddu, murukku, and halwa are shared with friends and visitors.";
                        } else if (isThaiPongal) {
                            description = "Traditional Tamil harvest thanksgiving festival honoring the Sun God Surya and agricultural abundance, celebrated with ceremonial boiling of freshly harvested rice.";
                            etiquette = "Visitor Guidance: Experience traditional kolam chalk art at front entrances and attend morning thanksgiving poojas at historic Hindu temples.";
                        } else {
                            description = summary + " — celebrated across Sri Lanka with vibrant religious observances, traditional music, and joyful community gatherings.";
                            etiquette = "Visitor Guidance: Plan ahead for transport as public holiday timetables apply. Local celebrations offer deep insight into Sri Lanka's rich multicultural harmony.";
                        }

                        if (existing == null) {
                            IslandEvent newEvent = IslandEvent.builder()
                                    .slug(slug)
                                    .title(summary)
                                    .dateText(dateText)
                                    .eventDate(startDate)
                                    .endDate(endDateVal)
                                    .category(category)
                                    .badgeText(badge)
                                    .icon(icon)
                                    .description(description)
                                    .location(location)
                                    .details(etiquette)
                                    .displayOrder(order++)
                                    .isActive(true)
                                    .build();
                            islandEventRepository.save(newEvent);
                        } else {
                            existing.setEventDate(startDate);
                            existing.setEndDate(endDateVal);
                            existing.setCategory(category);
                            if (existing.getDateText() == null || existing.getDateText().isBlank()) {
                                existing.setDateText(dateText);
                            }
                            islandEventRepository.save(existing);
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.error("Failed to sync Sri Lanka calendar from API: {}", e.getMessage(), e);
        }

        return getAllEvents();
    }

    private String slugify(String text) {
        if (text == null) return "event-" + System.currentTimeMillis();
        return text.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }
}
