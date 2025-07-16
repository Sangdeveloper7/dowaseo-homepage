package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.IntroduceDao;
import com.withhelp.coomooz.data.dto.IntroduceDto;
import com.withhelp.coomooz.data.entity.Introduce;
import com.withhelp.coomooz.service.IntroduceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IntroduceServiceImpl implements IntroduceService {

    private final IntroduceDao introduceDao;

    @Override
    public IntroduceDto getIntroduce(Long id) {
        Introduce introduce = introduceDao.getIntroduce(id).orElseThrow(() -> new RuntimeException("Introduce not found"));
        return IntroduceDto.builder()
                .id(introduce.getId())
                .content(introduce.getContent())
                .createdAt(introduce.getCreatedAt())
                .build();
    }

    @Override
    public List<IntroduceDto> getAllIntroduces() {
        return introduceDao.getAllIntroduces().stream().map(introduce -> IntroduceDto.builder()
                .id(introduce.getId())
                .content(introduce.getContent())
                .createdAt(introduce.getCreatedAt())
                .build()).collect(Collectors.toList());
    }

    @Override
    public IntroduceDto saveIntroduce(IntroduceDto introduceDto) {
        Introduce introduce = Introduce.builder()
                .content(introduceDto.getContent())
                .build();
        Introduce savedIntroduce = introduceDao.saveIntroduce(introduce);
        return IntroduceDto.builder()
                .id(savedIntroduce.getId())
                .content(savedIntroduce.getContent())
                .createdAt(savedIntroduce.getCreatedAt())
                .build();
    }

    @Override
    public IntroduceDto updateIntroduce(Long id, IntroduceDto introduceDto) {
        Introduce introduce = introduceDao.getIntroduce(id).orElseThrow(() -> new RuntimeException("Introduce not found"));
        introduce.updateContent(introduceDto.getContent());
        Introduce updatedIntroduce = introduceDao.saveIntroduce(introduce);
        return IntroduceDto.builder()
                .id(updatedIntroduce.getId())
                .content(updatedIntroduce.getContent())
                .createdAt(updatedIntroduce.getCreatedAt())
                .build();
    }

    @Override
    public void deleteIntroduce(Long id) {
        introduceDao.deleteIntroduce(id);
    }

    @Override
    public IntroduceDto getLatestIntroduce() {
        Introduce introduce = introduceDao.getLatestIntroduce().orElseThrow(() -> new RuntimeException("Introduce not found"));
        return IntroduceDto.builder()
                .id(introduce.getId())
                .content(introduce.getContent())
                .createdAt(introduce.getCreatedAt())
                .build();
    }
}