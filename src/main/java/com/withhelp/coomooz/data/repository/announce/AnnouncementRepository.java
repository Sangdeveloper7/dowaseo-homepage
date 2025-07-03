package com.withhelp.coomooz.data.repository.announce;

import com.withhelp.coomooz.data.entity.announcepage.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository("AnnouncementRepository")
public interface AnnouncementRepository extends JpaRepository<Announcement,Long> {
    Announcement findByUid(Long uid);
    Announcement deleteByUid(Long uid);
    Announcement readByUid (Long uid);

}
