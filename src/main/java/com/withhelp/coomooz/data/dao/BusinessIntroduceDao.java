package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.BusinessIntroduce;

import java.util.List;
import java.util.Optional;

public interface BusinessIntroduceDao {
    Optional<BusinessIntroduce> getBusinessIntroduce(Long id);
    List<BusinessIntroduce> getAllBusinessIntroduces();
    BusinessIntroduce saveBusinessIntroduce(BusinessIntroduce businessIntroduce);
    void deleteBusinessIntroduce(Long id);
    Optional<BusinessIntroduce> getLatestBusinessIntroduce();
}
