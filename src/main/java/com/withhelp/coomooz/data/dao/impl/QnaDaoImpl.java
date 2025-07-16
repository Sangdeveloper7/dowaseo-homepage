package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.QnaDao;
import com.withhelp.coomooz.data.entity.Qna;
import com.withhelp.coomooz.data.repository.QnaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QnaDaoImpl implements QnaDao {

    private final QnaRepository qnaRepository;

    @Autowired
    public QnaDaoImpl(QnaRepository qnaRepository) {
        this.qnaRepository = qnaRepository;
    }

    @Override
    public Qna createQna(Qna qna) {
        return qnaRepository.save(qna);
    }

    @Override
    public Optional<Qna> getQna(Long id) {
        return qnaRepository.findById(id);
    }

    @Override
    public List<Qna> getAllQnas() {
        return qnaRepository.findAll();
    }

    @Override
    public Qna updateQna(Qna qna) {
        return qnaRepository.save(qna);
    }

    @Override
    public void deleteQna(Long id) {
        qnaRepository.deleteById(id);
    }
}
