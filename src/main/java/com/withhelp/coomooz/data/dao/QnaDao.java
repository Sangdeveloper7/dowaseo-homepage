package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Qna;

import java.util.List;
import java.util.Optional;

public interface QnaDao {
    Qna createQna(Qna qna);
    Optional<Qna> getQna(Long id);
    List<Qna> getAllQnas();
    Qna updateQna(Qna qna);
    void deleteQna(Long id);
}
