package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.NoticeDto;
import com.withhelp.coomooz.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

    private final NoticeService noticeService;

    @Autowired
    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    @PostMapping
    public ResponseEntity<NoticeDto> createNotice(@RequestBody NoticeDto noticeDto) {
        NoticeDto createdNotice = noticeService.createNotice(noticeDto);
        return new ResponseEntity<>(createdNotice, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoticeDto> getNotice(@PathVariable Long id) {
        NoticeDto notice = noticeService.getNotice(id);
        return notice != null ? new ResponseEntity<>(notice, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<NoticeDto>> getAllNotices() {
        List<NoticeDto> notices = noticeService.getAllNotices();
        return new ResponseEntity<>(notices, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoticeDto> updateNotice(@PathVariable Long id, @RequestBody NoticeDto noticeDto) {
        NoticeDto updatedNotice = noticeService.updateNotice(id, noticeDto);
        return updatedNotice != null ? new ResponseEntity<>(updatedNotice, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {
        noticeService.deleteNotice(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}/view-count")
    public ResponseEntity<NoticeDto> incrementViewCount(@PathVariable Long id) {
        NoticeDto updatedNotice = noticeService.incrementViewCount(id);
        return updatedNotice != null ? new ResponseEntity<>(updatedNotice, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/change/visible/{status}/{id}")
    public ResponseEntity<Void> changeVisible(@PathVariable boolean status, @PathVariable Long id) {
        noticeService.changeVisible(id, status);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
