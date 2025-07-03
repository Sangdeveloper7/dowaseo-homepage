package com.withhelp.coomooz.data.repository.main;



import com.withhelp.coomooz.data.entity.mainpage.Achievements;
import org.springframework.stereotype.Repository;

@Repository("AchievementsRepository")
public interface AchievementsRepository {
    Achievements findByUid(Long uid);
    Achievements deleteByUid(Long uid);
    Achievements readByUid (Long uid);
}
