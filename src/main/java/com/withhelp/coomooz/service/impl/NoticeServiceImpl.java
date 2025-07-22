package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.NoticeDao;
import com.withhelp.coomooz.data.dto.NoticeDto;
import com.withhelp.coomooz.data.entity.Notice;
import com.withhelp.coomooz.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeDao noticeDao;

    @Autowired
    public NoticeServiceImpl(NoticeDao noticeDao) {
        this.noticeDao = noticeDao;
    }

    @Override
    public NoticeDto createNotice(NoticeDto noticeDto) {
        Notice notice = new Notice();
        notice.setTitle(noticeDto.getTitle());
        notice.setContent(noticeDto.getContent());
        notice.setKeyword(noticeDto.getKeyword());
        notice.setViewCount(0);
        notice.setCreatedAt(LocalDateTime.now());
        notice.setVisible(noticeDto.isVisible());

        Notice savedNotice = noticeDao.createNotice(notice);

        return convertToDto(savedNotice);
    }

    @Override
    public NoticeDto getNotice(Long id) {
        return noticeDao.getNotice(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<NoticeDto> getAllNotices() {
        return noticeDao.getAllNotices().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public NoticeDto updateNotice(Long id, NoticeDto noticeDto) {
        Optional<Notice> optionalNotice = noticeDao.getNotice(id);
        if (optionalNotice.isPresent()) {
            Notice notice = optionalNotice.get();
            notice.setTitle(noticeDto.getTitle());
            notice.setContent(noticeDto.getContent());
            notice.setKeyword(noticeDto.getKeyword());
            notice.setVisible(noticeDto.isVisible());
            // viewCount는 incrementViewCount를 통해 변경되므로 업데이트 시에는 변경하지 않음
            Notice updatedNotice = noticeDao.updateNotice(notice);
            return convertToDto(updatedNotice);
        } else {
            return null;
        }
    }

    @Override
    public void deleteNotice(Long id) {
        noticeDao.deleteNotice(id);
    }

    @Override
    public NoticeDto incrementViewCount(Long id) {
        Optional<Notice> optionalNotice = noticeDao.getNotice(id);
        if (optionalNotice.isPresent()) {
            Notice notice = optionalNotice.get();
            notice.setViewCount(notice.getViewCount() + 1);
            Notice updatedNotice = noticeDao.updateNotice(notice);
            return convertToDto(updatedNotice);
        } else {
            return null;
        }
    }

    @Override
    public void changeVisible(Long id, boolean visible) {
        Optional<Notice> optionalNotice = noticeDao.getNotice(id);
        if (optionalNotice.isPresent()) {
            Notice notice = optionalNotice.get();
            notice.setVisible(visible);
            noticeDao.updateNotice(notice);
        } else {
            throw new RuntimeException("Notice not found with id: " + id);
        }
    }

    private NoticeDto convertToDto(Notice notice) {
        NoticeDto dto = new NoticeDto();
        dto.setId(notice.getId());
        dto.setTitle(notice.getTitle());
        dto.setContent(notice.getContent());
        dto.setCreatedAt(notice.getCreatedAt());
        dto.setViewCount(notice.getViewCount());
        dto.setKeyword(notice.getKeyword());
        dto.setVisible(notice.isVisible());
        return dto;
    }
}
