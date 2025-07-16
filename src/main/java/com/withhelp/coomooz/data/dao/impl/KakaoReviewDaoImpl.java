package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.KakaoReviewDao;
import com.withhelp.coomooz.data.entity.KakaoReview;
import com.withhelp.coomooz.data.repository.KakaoReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KakaoReviewDaoImpl implements KakaoReviewDao {

    private final KakaoReviewRepository kakaoReviewRepository;

    @Autowired
    public KakaoReviewDaoImpl(KakaoReviewRepository kakaoReviewRepository) {
        this.kakaoReviewRepository = kakaoReviewRepository;
    }

    @Override
    public KakaoReview createReview(KakaoReview kakaoReview) {
        return kakaoReviewRepository.save(kakaoReview);
    }

    @Override
    public Optional<KakaoReview> getReview(Long id) {
        return kakaoReviewRepository.findById(id);
    }

    @Override
    public List<KakaoReview> getAllReviews() {
        return kakaoReviewRepository.findAll();
    }

    @Override
    public KakaoReview updateReview(KakaoReview kakaoReview) {
        return kakaoReviewRepository.save(kakaoReview);
    }

    @Override
    public void deleteReview(Long id) {
        kakaoReviewRepository.deleteById(id);
    }

    @Override
    public List<KakaoReview> getVisibleReviews() {
        return kakaoReviewRepository.findByVisibleTrue();
    }
}
