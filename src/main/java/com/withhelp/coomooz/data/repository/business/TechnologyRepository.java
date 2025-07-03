package com.withhelp.coomooz.data.repository.business;

import com.withhelp.coomooz.data.entity.businesspage.Technology;
import org.springframework.stereotype.Repository;

@Repository("TechnologyRepository")
public interface TechnologyRepository {
    Technology findByUid(Long uid);
    Technology deleteByUid(Long uid);
    Technology readByUid (Long uid);
}
