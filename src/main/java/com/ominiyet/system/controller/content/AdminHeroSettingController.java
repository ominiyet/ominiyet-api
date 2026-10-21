package com.ominiyet.system.controller.content;

import com.ominiyet.system.dto.request.content.HeroSettingRequest;
import com.ominiyet.system.dto.response.content.HeroSettingResponse;
import com.ominiyet.system.service.content.HeroSettingService;
import com.ominiyet.system.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/hero-settings")
@Slf4j
public class AdminHeroSettingController {

    private final HeroSettingService heroSettingService;

    public AdminHeroSettingController(HeroSettingService heroSettingService) {
        this.heroSettingService = heroSettingService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSettingResponse>> getHeroSetting() {
        HeroSettingResponse response = heroSettingService.getHeroSetting();
        return ResponseEntity.ok(ApiResponse.ok("Hero settings retrieved successfully.", response));
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('HOST', 'ADMIN')")
    public ResponseEntity<ApiResponse<HeroSettingResponse>> updateHeroSetting(
            @Valid @RequestBody HeroSettingRequest request) {
        log.info("Admin updating hero mode to {}", request.getHeroMode());
        HeroSettingResponse response = heroSettingService.updateHeroSetting(request);
        return ResponseEntity.ok(ApiResponse.ok("Hero settings updated successfully.", response));
    }
}
