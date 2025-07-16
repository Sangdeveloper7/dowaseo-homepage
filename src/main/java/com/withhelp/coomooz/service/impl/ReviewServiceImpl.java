package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.ReviewDao;
import com.withhelp.coomooz.data.dto.ReviewDto;
import com.withhelp.coomooz.data.entity.Review;
import com.withhelp.coomooz.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewDao reviewDao;

    @Override
    public ReviewDto getReview(Long id) {
        Review review = reviewDao.getReview(id).orElseThrow(() -> new RuntimeException("Review not found"));
        return ReviewDto.builder()
                .id(review.getId())
                .content(review.getContent())
                .createdAt(review.getCreatedAt())
                .build();
    }

    @Override
    public List<ReviewDto> getAllReviews() {
        return reviewDao.getAllReviews().stream().map(review -> ReviewDto.builder()
                .id(review.getId())
                .content(review.getContent())
                .createdAt(review.getCreatedAt())
                .build()).collect(Collectors.toList());
    }

    @Override
    public ReviewDto saveReview(ReviewDto reviewDto) {
        Review review = Review.builder()
                .content(reviewDto.getContent())
                .build();
        Review savedReview = reviewDao.saveReview(review);
        return ReviewDto.builder()
                .id(savedReview.getId())
                .content(savedReview.getContent())
                .createdAt(savedReview.getCreatedAt())
                .build();
    }

    @Override
    public ReviewDto updateReview(Long id, ReviewDto reviewDto) {
        Review review = reviewDao.getReview(id).orElseThrow(() -> new RuntimeException("Review not found"));
        review.updateContent(reviewDto.getContent());
        Review updatedReview = reviewDao.saveReview(review);
        return ReviewDto.builder()
                .id(updatedReview.getId())
                .content(updatedReview.getContent())
                .createdAt(updatedReview.getCreatedAt())
                .build();
    }

    @Override
    public void deleteReview(Long id) {
        reviewDao.deleteReview(id);
    }

    @Override
    public ReviewDto getLatestReview() {
        Review review = reviewDao.getLatestReview().orElseThrow(() -> new RuntimeException("Review not found"));
        return ReviewDto.builder()
                .id(review.getId())
                .content(review.getContent())
                .createdAt(review.getCreatedAt())
                .build();
    }
}