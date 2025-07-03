package com.withhelp.coomooz.data.repository.business;

import com.withhelp.coomooz.data.entity.businesspage.ReadEducation;
import org.springframework.stereotype.Repository;

@Repository("ReadEducationRepository")
public interface ReadEducationRepository {
    ReadEducation findByUid(Long uid);
    ReadEducation deleteByUid(Long uid);
    ReadEducation readByUid (Long uid);
}
