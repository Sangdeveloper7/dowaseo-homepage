package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.KakaoReviewDto;

import java.util.List;

public interface KakaoReviewService {
    KakaoReviewDto createReview(KakaoReviewDto kakaoReviewDto);
    KakaoReviewDto getReview(Long id);
    List<KakaoReviewDto> getAllReviews();
    KakaoReviewDto updateReview(Long id, KakaoReviewDto kakaoReviewDto);
    void deleteReview(Long id);
    List<KakaoReviewDto> getVisibleReviews();
    KakaoReviewDto updateReviewVisibility(Long id, boolean visible);
}
