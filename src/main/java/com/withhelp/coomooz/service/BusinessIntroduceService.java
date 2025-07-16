package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.BusinessIntroduceDto;

import java.util.List;

public interface BusinessIntroduceService {
    BusinessIntroduceDto getBusinessIntroduce(Long id);
    List<BusinessIntroduceDto> getAllBusinessIntroduces();
    BusinessIntroduceDto saveBusinessIntroduce(BusinessIntroduceDto businessIntroduceDto);
    BusinessIntroduceDto updateBusinessIntroduce(Long id, BusinessIntroduceDto businessIntroduceDto);
    void deleteBusinessIntroduce(Long id);
    BusinessIntroduceDto getLatestBusinessIntroduce();
}
