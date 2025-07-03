package com.withhelp.coomooz.data.repository.main;




import com.withhelp.coomooz.data.entity.mainpage.Partner;
import org.springframework.stereotype.Repository;

@Repository("PartnerRepository")
public interface PartnerRepository {
    Partner findByUid(Long uid);
    Partner deleteByUid(Long uid);
    Partner readByUid (Long uid);
}
