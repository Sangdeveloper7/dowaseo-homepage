package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.BusinessIntroduceDao;
import com.withhelp.coomooz.data.dto.BusinessIntroduceDto;
import com.withhelp.coomooz.data.entity.BusinessIntroduce;
import com.withhelp.coomooz.service.BusinessIntroduceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BusinessIntroduceServiceImpl implements BusinessIntroduceService {

    private final BusinessIntroduceDao businessIntroduceDao;

    @Override
    public BusinessIntroduceDto getBusinessIntroduce(Long id) {
        BusinessIntroduce businessIntroduce = businessIntroduceDao.getBusinessIntroduce(id).orElseThrow(() -> new RuntimeException("BusinessIntroduce not found"));
        return BusinessIntroduceDto.builder()
                .id(businessIntroduce.getId())
                .content(businessIntroduce.getContent())
                .createdAt(businessIntroduce.getCreatedAt())
                .build();
    }

    @Override
    public List<BusinessIntroduceDto> getAllBusinessIntroduces() {
        return businessIntroduceDao.getAllBusinessIntroduces().stream().map(businessIntroduce -> BusinessIntroduceDto.builder()
                .id(businessIntroduce.getId())
                .content(businessIntroduce.getContent())
                .createdAt(businessIntroduce.getCreatedAt())
                .build()).collect(Collectors.toList());
    }

    @Override
    public BusinessIntroduceDto saveBusinessIntroduce(BusinessIntroduceDto businessIntroduceDto) {
        BusinessIntroduce businessIntroduce = BusinessIntroduce.builder()
                .content(businessIntroduceDto.getContent())
                .build();
        BusinessIntroduce savedBusinessIntroduce = businessIntroduceDao.saveBusinessIntroduce(businessIntroduce);
        return BusinessIntroduceDto.builder()
                .id(savedBusinessIntroduce.getId())
                .content(savedBusinessIntroduce.getContent())
                .createdAt(savedBusinessIntroduce.getCreatedAt())
                .build();
    }

    @Override
    public BusinessIntroduceDto updateBusinessIntroduce(Long id, BusinessIntroduceDto businessIntroduceDto) {
        BusinessIntroduce businessIntroduce = businessIntroduceDao.getBusinessIntroduce(id).orElseThrow(() -> new RuntimeException("BusinessIntroduce not found"));
        businessIntroduce.updateContent(businessIntroduceDto.getContent());
        BusinessIntroduce updatedBusinessIntroduce = businessIntroduceDao.saveBusinessIntroduce(businessIntroduce);
        return BusinessIntroduceDto.builder()
                .id(updatedBusinessIntroduce.getId())
                .content(updatedBusinessIntroduce.getContent())
                .createdAt(updatedBusinessIntroduce.getCreatedAt())
                .build();
    }

    @Override
    public void deleteBusinessIntroduce(Long id) {
        businessIntroduceDao.deleteBusinessIntroduce(id);
    }

    @Override
    public BusinessIntroduceDto getLatestBusinessIntroduce() {
        BusinessIntroduce businessIntroduce = businessIntroduceDao.getLatestBusinessIntroduce().orElseThrow(() -> new RuntimeException("BusinessIntroduce not found"));
        return BusinessIntroduceDto.builder()
                .id(businessIntroduce.getId())
                .content(businessIntroduce.getContent())
                .createdAt(businessIntroduce.getCreatedAt())
                .build();
    }
}