package com.withhelp.coomooz.data.repository.introduce;



import com.withhelp.coomooz.data.entity.introducepage.Location;
import org.springframework.stereotype.Repository;

@Repository("LocationRepository")
public interface LocationRepository {
    Location findByUid(Long uid);
    Location deleteByUid(Long uid);
    Location readByUid (Long uid);
}
