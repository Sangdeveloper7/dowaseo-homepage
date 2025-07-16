package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.KakaoReview;

import java.util.List;
import java.util.Optional;

public interface KakaoReviewDao {
    KakaoReview createReview(KakaoReview kakaoReview);
    Optional<KakaoReview> getReview(Long id);
    List<KakaoReview> getAllReviews();
    KakaoReview updateReview(KakaoReview kakaoReview);
    void deleteReview(Long id);
    List<KakaoReview> getVisibleReviews();
}
