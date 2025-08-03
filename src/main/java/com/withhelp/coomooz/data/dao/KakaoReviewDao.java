package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.KakaoReview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface KakaoReviewDao {
    KakaoReview createReview(KakaoReview kakaoReview);
    Optional<KakaoReview> getReview(Long id);
    Page<KakaoReview> getAllReviews(Pageable pageable);
    KakaoReview updateReview(KakaoReview kakaoReview);
    void deleteReview(Long id);
    Page<KakaoReview> getVisibleReviews(Pageable pageable);
}
