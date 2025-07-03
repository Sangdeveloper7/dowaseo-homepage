package com.withhelp.coomooz.data.repository.main;



import com.withhelp.coomooz.data.entity.mainpage.CoreService;
import org.springframework.stereotype.Repository;

@Repository("CoreServiceRepository")
public interface CoreServiceRepository {
    CoreService findByUid(Long uid);
    CoreService deleteByUid(Long uid);
    CoreService readByUid (Long uid);
}
