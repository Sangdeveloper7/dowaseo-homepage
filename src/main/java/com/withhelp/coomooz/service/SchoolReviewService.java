package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.SchoolReviewDto;

import java.util.List;

public interface SchoolReviewService {
    SchoolReviewDto createReview(SchoolReviewDto schoolReviewDto);
    SchoolReviewDto getReview(Long id);
    List<SchoolReviewDto> getAllReviews();
    SchoolReviewDto updateReview(Long id, SchoolReviewDto schoolReviewDto);
    void deleteReview(Long id);
    List<SchoolReviewDto> getVisibleReviews();
    SchoolReviewDto updateReviewVisibility(Long id, boolean visible);
}
