package com.withhelp.coomooz.data.repository.main;



import com.withhelp.coomooz.data.entity.mainpage.VissionMission;
import org.springframework.stereotype.Repository;

@Repository("VissionMissionRepository")
public interface VissionMissionRepository {
    VissionMission findByUid(Long uid);
    VissionMission deleteByUid(Long uid);
    VissionMission readByUid (Long uid);
}
