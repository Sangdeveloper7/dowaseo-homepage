package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.AnnounceDto;

import java.util.List;

public interface AnnounceService {
    AnnounceDto getAnnounce(Long id);
    List<AnnounceDto> getAllAnnounces();
    AnnounceDto saveAnnounce(AnnounceDto announceDto);
    AnnounceDto updateAnnounce(Long id, AnnounceDto announceDto);
    void deleteAnnounce(Long id);
    AnnounceDto getLatestAnnounce();
}
