package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.NoticeDto;

import java.util.List;

public interface NoticeService {
    NoticeDto createNotice(NoticeDto noticeDto);
    NoticeDto getNotice(Long id);
    List<NoticeDto> getAllNotices();
    NoticeDto updateNotice(Long id, NoticeDto noticeDto);
    void deleteNotice(Long id);
    NoticeDto incrementViewCount(Long id);
    void changeVisible(Long id, boolean visible);
}
