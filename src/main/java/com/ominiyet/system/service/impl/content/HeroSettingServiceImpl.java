package com.ominiyet.system.service.impl.content;

import com.ominiyet.system.dto.request.content.HeroSettingRequest;
import com.ominiyet.system.dto.response.content.HeroSettingResponse;
import com.ominiyet.system.entity.content.HeroSetting;
import com.ominiyet.system.repository.content.HeroSettingRepository;
import com.ominiyet.system.service.content.HeroSettingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class HeroSettingServiceImpl implements HeroSettingService {

    private final HeroSettingRepository heroSettingRepository;

    public HeroSettingServiceImpl(HeroSettingRepository heroSettingRepository) {
        this.heroSettingRepository = heroSettingRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public HeroSettingResponse getHeroSetting() {
        HeroSetting setting = heroSettingRepository.findFirstByOrderByCreatedAtAsc()
                .orElseGet(this::createDefaultSetting);
        return HeroSettingResponse.fromEntity(setting);
    }

    @Override
    @Transactional
    public HeroSettingResponse updateHeroSetting(HeroSettingRequest request) {
        HeroSetting setting = heroSettingRepository.findFirstByOrderByCreatedAtAsc()
                .orElseGet(this::createDefaultSetting);

        if (request.getHeroMode() != null && !request.getHeroMode().isBlank()) {
            setting.setHeroMode(request.getHeroMode().toUpperCase().trim());
        }
        if (request.getVideoDesktopUrl() != null) {
            setting.setVideoDesktopUrl(request.getVideoDesktopUrl().trim());
        }
        if (request.getVideoMobileUrl() != null) {
            setting.setVideoMobileUrl(request.getVideoMobileUrl().trim());
        }
        if (request.getVideoLocation() != null) {
            setting.setVideoLocation(request.getVideoLocation().trim());
        }
        if (request.getVideoTitle() != null) {
            setting.setVideoTitle(request.getVideoTitle().trim());
        }
        if (request.getVideoSubTitle() != null) {
            setting.setVideoSubTitle(request.getVideoSubTitle().trim());
        }
        if (request.getVideoPrimaryButtonText() != null) {
            setting.setVideoPrimaryButtonText(request.getVideoPrimaryButtonText().trim());
        }
        if (request.getVideoPrimaryButtonLink() != null) {
            setting.setVideoPrimaryButtonLink(request.getVideoPrimaryButtonLink().trim());
        }
        if (request.getVideoShowPrimaryButton() != null) {
            setting.setVideoShowPrimaryButton(request.getVideoShowPrimaryButton());
        }
        if (request.getVideoSecondaryButtonText() != null) {
            setting.setVideoSecondaryButtonText(request.getVideoSecondaryButtonText().trim());
        }
        if (request.getVideoSecondaryButtonLink() != null) {
            setting.setVideoSecondaryButtonLink(request.getVideoSecondaryButtonLink().trim());
        }
        if (request.getVideoShowSecondaryButton() != null) {
            setting.setVideoShowSecondaryButton(request.getVideoShowSecondaryButton());
        }
        if (request.getVideoWhatsappText() != null) {
            setting.setVideoWhatsappText(request.getVideoWhatsappText().trim());
        }
        if (request.getVideoWhatsappLink() != null) {
            setting.setVideoWhatsappLink(request.getVideoWhatsappLink().trim());
        }
        if (request.getVideoShowWhatsapp() != null) {
            setting.setVideoShowWhatsapp(request.getVideoShowWhatsapp());
        }
        if (request.getVideoTelegramText() != null) {
            setting.setVideoTelegramText(request.getVideoTelegramText().trim());
        }
        if (request.getVideoTelegramLink() != null) {
            setting.setVideoTelegramLink(request.getVideoTelegramLink().trim());
        }
        if (request.getVideoShowTelegram() != null) {
            setting.setVideoShowTelegram(request.getVideoShowTelegram());
        }

        HeroSetting saved = heroSettingRepository.save(setting);
        log.info("Updated Hero Setting: Mode={}", saved.getHeroMode());
        return HeroSettingResponse.fromEntity(saved);
    }

    private HeroSetting createDefaultSetting() {
        HeroSetting defaultSetting = HeroSetting.builder()
                .heroMode("SLIDER")
                .videoDesktopUrl("https://assets.mixkit.co/videos/preview/mixkit-aerial-view-of-waves-reaching-the-beach-42998-large.mp4")
                .videoMobileUrl("https://assets.mixkit.co/videos/preview/mixkit-aerial-view-of-waves-reaching-the-beach-42998-large.mp4")
                .videoLocation("UNAWATUNA · SRI LANKA")
                .videoTitle("Barefoot Luxury by the Indian Ocean")
                .videoSubTitle("Wake to turquoise waters, golden sunsets, and private sanctuary at Ominiyet Villa.")
                .videoPrimaryButtonText("Browse Packages")
                .videoPrimaryButtonLink("#packages")
                .videoShowPrimaryButton(true)
                .videoSecondaryButtonText("Chat on WhatsApp")
                .videoSecondaryButtonLink("https://wa.me/94706459413")
                .videoShowSecondaryButton(true)
                .videoWhatsappText("WhatsApp")
                .videoWhatsappLink("https://wa.me/94706459413")
                .videoShowWhatsapp(true)
                .videoTelegramText("Telegram")
                .videoTelegramLink("https://t.me/+94706459413")
                .videoShowTelegram(true)
                .build();
        return heroSettingRepository.save(defaultSetting);
    }
}
