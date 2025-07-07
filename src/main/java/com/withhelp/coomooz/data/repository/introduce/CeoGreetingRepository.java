package com.withhelp.coomooz.data.repository.introduce;



import com.withhelp.coomooz.data.entity.introducepage.CeoGreeting;
import org.springframework.beans.PropertyValues;
import org.springframework.stereotype.Repository;

@Repository("CeoGreetingRepository")
public interface CeoGreetingRepository {
    CeoGreeting findByUid(Long uid);
    CeoGreeting deleteByUid(Long uid);
    CeoGreeting readByUid (Long uid);

    CeoGreeting save(CeoGreeting ceoGreeting);

}
