package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.MainDao;
import com.withhelp.coomooz.data.dto.MainDto;
import com.withhelp.coomooz.data.entity.Main;
import com.withhelp.coomooz.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MainServiceImpl implements MainService {

    private final MainDao mainDao;

    @Autowired
    public MainServiceImpl(MainDao mainDao) {
        this.mainDao = mainDao;
    }

    @Override
    public MainDto createMain(MainDto mainDto) {
        Main main = new Main();
        main.setContent(mainDto.getContent());
        main.setCreatedAt(LocalDateTime.now());

        Main savedMain = mainDao.createMain(main);

        return convertToDto(savedMain);
    }

    @Override
    public MainDto getMain(Long id) {
        return mainDao.getMain(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<MainDto> getAllMains() {
        return mainDao.getAllMains().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public MainDto updateMain(Long id, MainDto mainDto) {
        Optional<Main> optionalMain = mainDao.getMain(id);
        if (optionalMain.isPresent()) {
            Main main = optionalMain.get();
            main.setContent(mainDto.getContent());
            Main updatedMain = mainDao.updateMain(main);
            return convertToDto(updatedMain);
        } else {
            return null;
        }
    }

    @Override
    public void deleteMain(Long id) {
        mainDao.deleteMain(id);
    }

    @Override
    public MainDto getLatestMainContent() {
        return mainDao.getLatestMainContent().map(this::convertToDto).orElse(null);
    }

    private MainDto convertToDto(Main main) {
        MainDto dto = new MainDto();
        dto.setId(main.getId());
        dto.setContent(main.getContent());
        dto.setCreatedAt(main.getCreatedAt());
        return dto;
    }
}
