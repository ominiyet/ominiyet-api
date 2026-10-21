package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.response.content.HeroSettingResponse;
import com.ominiyet.system.service.content.HeroSettingService;
import com.ominiyet.system.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/hero-settings")
@Slf4j
public class PublicHeroSettingController {

    private final HeroSettingService heroSettingService;

    public PublicHeroSettingController(HeroSettingService heroSettingService) {
        this.heroSettingService = heroSettingService;
    }

    /**
     * Public endpoint to fetch the active hero presentation mode (SLIDER vs VIDEO) and video settings.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<HeroSettingResponse>> getHeroSetting() {
        HeroSettingResponse response = heroSettingService.getHeroSetting();
        return ResponseEntity.ok(ApiResponse.ok("Hero settings retrieved successfully.", response));
    }
}
