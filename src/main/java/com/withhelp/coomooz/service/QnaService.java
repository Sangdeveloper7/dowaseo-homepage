package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.QnaDto;

import java.util.List;

public interface QnaService {
    QnaDto createQna(QnaDto qnaDto);
    QnaDto getQna(Long id);
    List<QnaDto> getAllQnas();
    QnaDto updateQna(Long id, QnaDto qnaDto);
    void deleteQna(Long id);
    QnaDto incrementHelpfulCount(Long id);
    void changeVisible(Long id, boolean visible);
}
