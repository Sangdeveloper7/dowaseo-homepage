package com.withhelp.coomooz.data.repository.business;

import com.withhelp.coomooz.data.entity.businesspage.Partnership;
import org.springframework.stereotype.Repository;

@Repository("PartnershipRepository")
public interface PartnershipRepository {
    Partnership findByUid(Long uid);
    Partnership deleteByUid(Long uid);
    Partnership readByUid (Long uid);
}

