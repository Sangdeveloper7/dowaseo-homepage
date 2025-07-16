package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.IntroduceDto;

import java.util.List;

public interface IntroduceService {
    IntroduceDto getIntroduce(Long id);
    List<IntroduceDto> getAllIntroduces();
    IntroduceDto saveIntroduce(IntroduceDto introduceDto);
    IntroduceDto updateIntroduce(Long id, IntroduceDto introduceDto);
    void deleteIntroduce(Long id);
    IntroduceDto getLatestIntroduce();
}
