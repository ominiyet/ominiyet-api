package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.HeroSettingRequest;
import com.ominiyet.system.dto.response.content.HeroSettingResponse;

public interface HeroSettingService {
    HeroSettingResponse getHeroSetting();
    HeroSettingResponse updateHeroSetting(HeroSettingRequest request);
}
