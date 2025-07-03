package com.withhelp.coomooz.data.repository.business;

import com.withhelp.coomooz.data.entity.businesspage.FutureVision;
import org.springframework.stereotype.Repository;

@Repository("FutureVisionRepository")
public interface FutureVisionRepository {
    FutureVision findByUid(Long uid);
    FutureVision deleteByUid(Long uid);
    FutureVision readByUid (Long uid);
}
