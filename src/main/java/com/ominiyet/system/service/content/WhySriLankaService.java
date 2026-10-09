package com.ominiyet.system.service.content;

import com.ominiyet.system.dto.request.content.WhySriLankaRequest;
import com.ominiyet.system.dto.response.content.WhySriLankaResponse;

import java.util.List;
import java.util.UUID;

public interface WhySriLankaService {

    List<WhySriLankaResponse> getActiveReasons();

    List<WhySriLankaResponse> getAllReasons();

    WhySriLankaResponse getReasonById(UUID id);

    WhySriLankaResponse createReason(WhySriLankaRequest request);

    WhySriLankaResponse updateReason(UUID id, WhySriLankaRequest request);

    void deleteReason(UUID id);

    WhySriLankaResponse toggleActive(UUID id);

    void reorderReasons(List<UUID> orderedIds);
}
