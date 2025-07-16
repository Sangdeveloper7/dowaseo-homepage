package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.MainDto;

import java.util.List;

public interface MainService {
    MainDto createMain(MainDto mainDto);
    MainDto getMain(Long id);
    List<MainDto> getAllMains();
    MainDto updateMain(Long id, MainDto mainDto);
    void deleteMain(Long id);
    MainDto getLatestMainContent();
}