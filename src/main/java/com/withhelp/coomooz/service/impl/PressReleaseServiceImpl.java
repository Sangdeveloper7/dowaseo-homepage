package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.PressReleaseDao;
import com.withhelp.coomooz.data.dto.PressReleaseDto;
import com.withhelp.coomooz.data.entity.PressRelease;
import com.withhelp.coomooz.service.PressReleaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PressReleaseServiceImpl implements PressReleaseService {

    private final PressReleaseDao pressReleaseDao;

    @Autowired
    public PressReleaseServiceImpl(PressReleaseDao pressReleaseDao) {
        this.pressReleaseDao = pressReleaseDao;
    }

    @Override
    public PressReleaseDto createPressRelease(PressReleaseDto pressReleaseDto) {
        PressRelease pressRelease = new PressRelease();
        pressRelease.setCompanyName(pressReleaseDto.getCompanyName());
        pressRelease.setTitle(pressReleaseDto.getTitle());
        pressRelease.setContent(pressReleaseDto.getContent());
        pressRelease.setLink(pressReleaseDto.getLink());
        pressRelease.setReleaseDate(LocalDateTime.now());
        pressRelease.setViewCount(0);
        pressRelease.setVisible(pressReleaseDto.isVisible());

        PressRelease savedPressRelease = pressReleaseDao.createPressRelease(pressRelease);

        return convertToDto(savedPressRelease);
    }

    @Override
    public PressReleaseDto getPressRelease(Long id) {
        return pressReleaseDao.getPressRelease(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<PressReleaseDto> getAllPressReleases() {
        return pressReleaseDao.getAllPressReleases().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PressReleaseDto updatePressRelease(Long id, PressReleaseDto pressReleaseDto) {
        Optional<PressRelease> optionalPressRelease = pressReleaseDao.getPressRelease(id);
        if (optionalPressRelease.isPresent()) {
            PressRelease pressRelease = optionalPressRelease.get();
            pressRelease.setCompanyName(pressReleaseDto.getCompanyName());
            pressRelease.setTitle(pressReleaseDto.getTitle());
            pressRelease.setContent(pressReleaseDto.getContent());
            pressRelease.setLink(pressReleaseDto.getLink());
            // releaseDate는 생성 시점에만 설정되므로 업데이트 시에는 변경하지 않음
            // viewCount는 incrementViewCount를 통해 변경되므로 업데이트 시에는 변경하지 않음
            pressRelease.setVisible(pressReleaseDto.isVisible());
            PressRelease updatedPressRelease = pressReleaseDao.updatePressRelease(pressRelease);
            return convertToDto(updatedPressRelease);
        } else {
            return null;
        }
    }

    @Override
    public void deletePressRelease(Long id) {
        pressReleaseDao.deletePressRelease(id);
    }

    @Override
    public PressReleaseDto incrementViewCount(Long id) {
        Optional<PressRelease> optionalPressRelease = pressReleaseDao.getPressRelease(id);
        if (optionalPressRelease.isPresent()) {
            PressRelease pressRelease = optionalPressRelease.get();
            pressRelease.setViewCount(pressRelease.getViewCount() + 1);
            PressRelease updatedPressRelease = pressReleaseDao.updatePressRelease(pressRelease);
            return convertToDto(updatedPressRelease);
        } else {
            return null;
        }
    }

    private PressReleaseDto convertToDto(PressRelease pressRelease) {
        PressReleaseDto dto = new PressReleaseDto();
        dto.setId(pressRelease.getId());
        dto.setCompanyName(pressRelease.getCompanyName());
        dto.setTitle(pressRelease.getTitle());
        dto.setContent(pressRelease.getContent());
        dto.setReleaseDate(pressRelease.getReleaseDate());
        dto.setLink(pressRelease.getLink());
        dto.setViewCount(pressRelease.getViewCount());
        dto.setVisible(pressRelease.isVisible());
        return dto;
    }

    @Override
    public List<PressReleaseDto> getVisiblePressReleases() {
        return pressReleaseDao.getVisiblePressReleases().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PressReleaseDto updateReleaseVisibility(Long id, boolean visible) {
        Optional<PressRelease> optionalPressRelease = pressReleaseDao.getPressRelease(id);
        if (optionalPressRelease.isPresent()) {
            PressRelease pressRelease = optionalPressRelease.get();
            pressRelease.setVisible(visible);
            PressRelease updatedPressRelease = pressReleaseDao.updatePressRelease(pressRelease);
            return convertToDto(updatedPressRelease);
        } else {
            return null;
        }
    }
}
