package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.KakaoReviewDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface KakaoReviewService {
    KakaoReviewDto createReview(KakaoReviewDto kakaoReviewDto);
    KakaoReviewDto getReview(Long id);
    Page<KakaoReviewDto> getAllReviews(Pageable pageable);
    KakaoReviewDto updateReview(Long id, KakaoReviewDto kakaoReviewDto);
    void deleteReview(Long id);
    Page<KakaoReviewDto> getVisibleReviews(Pageable pageable);
    KakaoReviewDto updateReviewVisibility(Long id, boolean visible);
}
