package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.KakaoReviewDao;
import com.withhelp.coomooz.data.entity.KakaoReview;
import com.withhelp.coomooz.data.repository.KakaoReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public Page<KakaoReview> getAllReviews(Pageable pageable) {
        return kakaoReviewRepository.findAll(pageable);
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
    public Page<KakaoReview> getVisibleReviews(Pageable pageable) {
        return kakaoReviewRepository.findByVisibleTrue(pageable);
    }
}
