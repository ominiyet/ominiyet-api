package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.HeroSlideRequest;
import com.ominiyet.system.dto.response.content.HeroSlideResponse;
import com.ominiyet.system.entity.content.HeroSlide;
import com.ominiyet.system.exceptions.NotFoundException;
import com.ominiyet.system.repository.content.HeroSlideRepository;
import com.ominiyet.system.service.content.HeroSlideService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class HeroSlideServiceImpl implements HeroSlideService {

    private final HeroSlideRepository heroSlideRepository;

    @Override
    @Transactional(readOnly = true)
    public List<HeroSlideResponse> getActiveSlides() {
        return heroSlideRepository.findByIsActiveTrueOrderByDisplayOrderAsc().stream()
                .map(HeroSlideResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<HeroSlideResponse> getAllSlides() {
        return heroSlideRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(HeroSlideResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HeroSlideResponse getSlideById(UUID id) {
        HeroSlide slide = heroSlideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hero slide not found with ID: " + id));
        return HeroSlideResponse.fromEntity(slide);
    }

    @Override
    @Transactional
    public HeroSlideResponse createSlide(HeroSlideRequest request) {
        int nextOrder = request.getDisplayOrder() != null ? request.getDisplayOrder() :
                (int) heroSlideRepository.count() + 1;

        HeroSlide slide = HeroSlide.builder()
                .imageUrl(request.getImageUrl())
                .mobileImageUrl(request.getMobileImageUrl())
                .location(request.getLocation())
                .label(request.getLabel())
                .subTitle(request.getSubTitle())
                .displayOrder(nextOrder)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .primaryButtonText(request.getPrimaryButtonText() != null ? request.getPrimaryButtonText() : "Browse Packages")
                .primaryButtonLink(request.getPrimaryButtonLink() != null ? request.getPrimaryButtonLink() : "#packages")
                .showPrimaryButton(request.getShowPrimaryButton() != null ? request.getShowPrimaryButton() : true)
                .secondaryButtonText(request.getSecondaryButtonText() != null ? request.getSecondaryButtonText() : "Chat on WhatsApp")
                .secondaryButtonLink(request.getSecondaryButtonLink() != null ? request.getSecondaryButtonLink() : "https://wa.me/94706459413")
                .showSecondaryButton(request.getShowSecondaryButton() != null ? request.getShowSecondaryButton() : true)
                .whatsappText(request.getWhatsappText() != null ? request.getWhatsappText() : "WhatsApp")
                .whatsappLink(request.getWhatsappLink() != null ? request.getWhatsappLink() : "https://wa.me/94706459413")
                .showWhatsapp(request.getShowWhatsapp() != null ? request.getShowWhatsapp() : true)
                .telegramText(request.getTelegramText() != null ? request.getTelegramText() : "Telegram")
                .telegramLink(request.getTelegramLink() != null ? request.getTelegramLink() : "https://t.me/+94706459413")
                .showTelegram(request.getShowTelegram() != null ? request.getShowTelegram() : true)
                .destinationName(request.getDestinationName())
                .destinationImage(request.getDestinationImage())
                .build();

        HeroSlide saved = heroSlideRepository.save(slide);
        log.info("Created new Hero Slide '{}' ({})", saved.getLabel(), saved.getId());
        return HeroSlideResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public HeroSlideResponse updateSlide(UUID id, HeroSlideRequest request) {
        HeroSlide slide = heroSlideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hero slide not found with ID: " + id));

        slide.setImageUrl(request.getImageUrl());
        slide.setMobileImageUrl(request.getMobileImageUrl());
        slide.setLocation(request.getLocation());
        slide.setLabel(request.getLabel());
        slide.setSubTitle(request.getSubTitle());

        if (request.getDisplayOrder() != null) {
            slide.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getIsActive() != null) {
            slide.setActive(request.getIsActive());
        }
        if (request.getPrimaryButtonText() != null) {
            slide.setPrimaryButtonText(request.getPrimaryButtonText());
        }
        if (request.getPrimaryButtonLink() != null) {
            slide.setPrimaryButtonLink(request.getPrimaryButtonLink());
        }
        if (request.getShowPrimaryButton() != null) {
            slide.setShowPrimaryButton(request.getShowPrimaryButton());
        }
        if (request.getSecondaryButtonText() != null) {
            slide.setSecondaryButtonText(request.getSecondaryButtonText());
        }
        if (request.getSecondaryButtonLink() != null) {
            slide.setSecondaryButtonLink(request.getSecondaryButtonLink());
        }
        if (request.getShowSecondaryButton() != null) {
            slide.setShowSecondaryButton(request.getShowSecondaryButton());
        }
        if (request.getWhatsappText() != null) {
            slide.setWhatsappText(request.getWhatsappText());
        }
        if (request.getWhatsappLink() != null) {
            slide.setWhatsappLink(request.getWhatsappLink());
        }
        if (request.getShowWhatsapp() != null) {
            slide.setShowWhatsapp(request.getShowWhatsapp());
        }
        if (request.getTelegramText() != null) {
            slide.setTelegramText(request.getTelegramText());
        }
        if (request.getTelegramLink() != null) {
            slide.setTelegramLink(request.getTelegramLink());
        }
        if (request.getShowTelegram() != null) {
            slide.setShowTelegram(request.getShowTelegram());
        }
        if (request.getDestinationName() != null) {
            slide.setDestinationName(request.getDestinationName());
        }
        if (request.getDestinationImage() != null) {
            slide.setDestinationImage(request.getDestinationImage());
        }

        HeroSlide updated = heroSlideRepository.save(slide);
        log.info("Updated Hero Slide '{}' ({})", updated.getLabel(), updated.getId());
        return HeroSlideResponse.fromEntity(updated);
    }

    @Override
    @Transactional
    public void deleteSlide(UUID id) {
        HeroSlide slide = heroSlideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hero slide not found with ID: " + id));
        heroSlideRepository.delete(slide);
        log.info("Deleted Hero Slide ID: {}", id);
    }

    @Override
    @Transactional
    public HeroSlideResponse toggleActive(UUID id) {
        HeroSlide slide = heroSlideRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Hero slide not found with ID: " + id));
        slide.setActive(!slide.isActive());
        HeroSlide saved = heroSlideRepository.save(slide);
        log.info("Toggled active status for Hero Slide ID {}: {}", id, saved.isActive());
        return HeroSlideResponse.fromEntity(saved);
    }

    @Override
    @Transactional
    public void reorderSlides(List<UUID> orderedIds) {
        if (orderedIds == null || orderedIds.isEmpty()) return;
        for (int i = 0; i < orderedIds.size(); i++) {
            UUID id = orderedIds.get(i);
            int order = i + 1;
            heroSlideRepository.findById(id).ifPresent(slide -> {
                slide.setDisplayOrder(order);
                heroSlideRepository.save(slide);
            });
        }
        log.info("Reordered {} hero slides", orderedIds.size());
    }
}
