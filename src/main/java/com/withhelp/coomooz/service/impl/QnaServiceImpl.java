package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.QnaDao;
import com.withhelp.coomooz.data.dto.QnaDto;
import com.withhelp.coomooz.data.entity.Qna;
import com.withhelp.coomooz.service.QnaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class QnaServiceImpl implements QnaService {

    private final QnaDao qnaDao;

    @Autowired
    public QnaServiceImpl(QnaDao qnaDao) {
        this.qnaDao = qnaDao;
    }

    @Override
    public QnaDto createQna(QnaDto qnaDto) {
        Qna qna = new Qna();
        qna.setTitle(qnaDto.getTitle());
        qna.setContent(qnaDto.getContent());
        qna.setHelpfulCount(0);
        qna.setCreatedAt(LocalDateTime.now());
        qna.setVisible(qnaDto.isVisible());

        Qna savedQna = qnaDao.createQna(qna);

        return convertToDto(savedQna);
    }

    @Override
    public QnaDto getQna(Long id) {
        return qnaDao.getQna(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<QnaDto> getAllQnas() {
        return qnaDao.getAllQnas().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public QnaDto updateQna(Long id, QnaDto qnaDto) {
        Optional<Qna> optionalQna = qnaDao.getQna(id);
        if (optionalQna.isPresent()) {
            Qna qna = optionalQna.get();
            qna.setTitle(qnaDto.getTitle());
            qna.setContent(qnaDto.getContent());
            qna.setVisible(qnaDto.isVisible());
            // helpfulCount는 incrementHelpfulCount를 통해 변경되므로 업데이트 시에는 변경하지 않음
            Qna updatedQna = qnaDao.updateQna(qna);
            return convertToDto(updatedQna);
        } else {
            return null;
        }
    }

    @Override
    public void deleteQna(Long id) {
        qnaDao.deleteQna(id);
    }

    @Override
    public QnaDto incrementHelpfulCount(Long id) {
        Optional<Qna> optionalQna = qnaDao.getQna(id);
        if (optionalQna.isPresent()) {
            Qna qna = optionalQna.get();
            qna.setHelpfulCount(qna.getHelpfulCount() + 1);
            Qna updatedQna = qnaDao.updateQna(qna);
            return convertToDto(updatedQna);
        } else {
            return null;
        }
    }

    @Override
    public void changeVisible(Long id, boolean visible) {
        Optional<Qna> optionalQna = qnaDao.getQna(id);
        if (optionalQna.isPresent()) {
            Qna qna = optionalQna.get();
            qna.setVisible(visible);
            qnaDao.updateQna(qna);
        } else {
            throw new RuntimeException("Qna not found with id: " + id);
        }
    }

    private QnaDto convertToDto(Qna qna) {
        QnaDto dto = new QnaDto();
        dto.setId(qna.getId());
        dto.setTitle(qna.getTitle());
        dto.setContent(qna.getContent());
        dto.setCreatedAt(qna.getCreatedAt());
        dto.setHelpfulCount(qna.getHelpfulCount());
        dto.setVisible(qna.isVisible());
        return dto;
    }
}
