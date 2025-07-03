package com.withhelp.coomooz.data.repository.business;

import com.withhelp.coomooz.data.entity.businesspage.BusinessIntroduce;
import org.springframework.stereotype.Repository;

@Repository("BusinessIntroduceRepository")
public interface BusinessIntroduceRepository {
    BusinessIntroduce findByUid(Long uid);
    BusinessIntroduce deleteByUid(Long uid);
    BusinessIntroduce readByUid (Long uid);
}

