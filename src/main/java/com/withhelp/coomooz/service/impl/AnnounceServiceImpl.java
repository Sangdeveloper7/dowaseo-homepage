package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.AnnounceDao;
import com.withhelp.coomooz.data.dto.AnnounceDto;
import com.withhelp.coomooz.data.entity.Announce;
import com.withhelp.coomooz.service.AnnounceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnnounceServiceImpl implements AnnounceService {

    private final AnnounceDao announceDao;

    @Override
    public AnnounceDto getAnnounce(Long id) {
        Announce announce = announceDao.getAnnounce(id).orElseThrow(() -> new RuntimeException("Announce not found"));
        return AnnounceDto.builder()
                .id(announce.getId())
                .content(announce.getContent())
                .createdAt(announce.getCreatedAt())
                .build();
    }

    @Override
    public List<AnnounceDto> getAllAnnounces() {
        return announceDao.getAllAnnounces().stream().map(announce -> AnnounceDto.builder()
                .id(announce.getId())
                .content(announce.getContent())
                .createdAt(announce.getCreatedAt())
                .build()).collect(Collectors.toList());
    }

    @Override
    public AnnounceDto saveAnnounce(AnnounceDto announceDto) {
        Announce announce = Announce.builder()
                .content(announceDto.getContent())
                .build();
        Announce savedAnnounce = announceDao.saveAnnounce(announce);
        return AnnounceDto.builder()
                .id(savedAnnounce.getId())
                .content(savedAnnounce.getContent())
                .createdAt(savedAnnounce.getCreatedAt())
                .build();
    }

    @Override
    public AnnounceDto updateAnnounce(Long id, AnnounceDto announceDto) {
        Announce announce = announceDao.getAnnounce(id).orElseThrow(() -> new RuntimeException("Announce not found"));
        announce.updateContent(announceDto.getContent());
        Announce updatedAnnounce = announceDao.saveAnnounce(announce);
        return AnnounceDto.builder()
                .id(updatedAnnounce.getId())
                .content(updatedAnnounce.getContent())
                .build();
    }

    @Override
    public void deleteAnnounce(Long id) {
        announceDao.deleteAnnounce(id);
    }

    @Override
    public AnnounceDto getLatestAnnounce() {
        Announce announce = announceDao.getLatestAnnounce().orElseThrow(() -> new RuntimeException("Announce not found"));
        return AnnounceDto.builder()
                .id(announce.getId())
                .content(announce.getContent())
                .createdAt(announce.getCreatedAt())
                .build();
    }
}