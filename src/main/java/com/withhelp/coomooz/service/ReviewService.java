package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.ReviewDto;

import java.util.List;

public interface ReviewService {
    ReviewDto getReview(Long id);
    List<ReviewDto> getAllReviews();
    ReviewDto saveReview(ReviewDto reviewDto);
    ReviewDto updateReview(Long id, ReviewDto reviewDto);
    void deleteReview(Long id);
    ReviewDto getLatestReview();
}
