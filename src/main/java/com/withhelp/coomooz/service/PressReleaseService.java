package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.PressReleaseDto;

import java.util.List;

public interface PressReleaseService {
    PressReleaseDto createPressRelease(PressReleaseDto pressReleaseDto);
    PressReleaseDto getPressRelease(Long id);
    List<PressReleaseDto> getAllPressReleases();
    PressReleaseDto updatePressRelease(Long id, PressReleaseDto pressReleaseDto);
    void deletePressRelease(Long id);
    PressReleaseDto incrementViewCount(Long id);
    List<PressReleaseDto> getVisiblePressReleases();
    PressReleaseDto updateReleaseVisibility(Long id, boolean visible);
}
