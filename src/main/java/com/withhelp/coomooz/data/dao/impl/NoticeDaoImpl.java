package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.NoticeDao;
import com.withhelp.coomooz.data.entity.Notice;
import com.withhelp.coomooz.data.repository.NoticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoticeDaoImpl implements NoticeDao {

    private final NoticeRepository noticeRepository;

    @Autowired
    public NoticeDaoImpl(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    @Override
    public Notice createNotice(Notice notice) {
        return noticeRepository.save(notice);
    }

    @Override
    public Optional<Notice> getNotice(Long id) {
        return noticeRepository.findById(id);
    }

    @Override
    public List<Notice> getAllNotices() {
        return noticeRepository.findAll();
    }

    @Override
    public Notice updateNotice(Notice notice) {
        return noticeRepository.save(notice);
    }

    @Override
    public void deleteNotice(Long id) {
        noticeRepository.deleteById(id);
    }
}
