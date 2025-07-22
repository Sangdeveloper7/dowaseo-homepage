package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.QnaDto;
import com.withhelp.coomooz.service.QnaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/qnas")
public class QnaController {

    private final QnaService qnaService;

    @Autowired
    public QnaController(QnaService qnaService) {
        this.qnaService = qnaService;
    }

    @PostMapping
    public ResponseEntity<QnaDto> createQna(@RequestBody QnaDto qnaDto) {
        QnaDto createdQna = qnaService.createQna(qnaDto);
        return new ResponseEntity<>(createdQna, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QnaDto> getQna(@PathVariable Long id) {
        QnaDto qna = qnaService.getQna(id);
        return qna != null ? new ResponseEntity<>(qna, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<QnaDto>> getAllQnas() {
        List<QnaDto> qnas = qnaService.getAllQnas();
        return new ResponseEntity<>(qnas, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QnaDto> updateQna(@PathVariable Long id, @RequestBody QnaDto qnaDto) {
        QnaDto updatedQna = qnaService.updateQna(id, qnaDto);
        return updatedQna != null ? new ResponseEntity<>(updatedQna, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQna(@PathVariable Long id) {
        qnaService.deleteQna(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}/helpful-count")
    public ResponseEntity<QnaDto> incrementHelpfulCount(@PathVariable Long id) {
        QnaDto updatedQna = qnaService.incrementHelpfulCount(id);
        return updatedQna != null ? new ResponseEntity<>(updatedQna, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/change/visible/{status}/{id}")
    public ResponseEntity<Void> changeVisible(@PathVariable boolean status, @PathVariable Long id) {
        qnaService.changeVisible(id, status);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
