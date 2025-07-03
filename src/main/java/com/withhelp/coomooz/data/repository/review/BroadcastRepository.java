package com.withhelp.coomooz.data.repository.review;



import com.withhelp.coomooz.data.entity.reviewpage.Broadcast;
import org.springframework.stereotype.Repository;

@Repository("BroadcastRepository")
public interface BroadcastRepository {
    Broadcast findByUid(Long uid);
    Broadcast deleteByUid(Long uid);
    Broadcast readByUid (Long uid);
}
