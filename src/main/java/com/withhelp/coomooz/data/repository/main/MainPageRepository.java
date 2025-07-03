package com.withhelp.coomooz.data.repository.main;



import com.withhelp.coomooz.data.entity.mainpage.MainPage;
import org.springframework.stereotype.Repository;

@Repository("MainPageRepository")
public interface MainPageRepository {
    MainPage findByUid(Long uid);
    MainPage deleteByUid(Long uid);
    MainPage readByUid (Long uid);
}
