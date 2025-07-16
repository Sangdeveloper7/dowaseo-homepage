package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Notice;

import java.util.List;
import java.util.Optional;

public interface NoticeDao {
    Notice createNotice(Notice notice);
    Optional<Notice> getNotice(Long id);
    List<Notice> getAllNotices();
    Notice updateNotice(Notice notice);
    void deleteNotice(Long id);
}
