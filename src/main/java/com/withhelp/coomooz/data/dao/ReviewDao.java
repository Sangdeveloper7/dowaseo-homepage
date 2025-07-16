package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Review;

import java.util.List;
import java.util.Optional;

public interface ReviewDao {
    Optional<Review> getReview(Long id);
    List<Review> getAllReviews();
    Review saveReview(Review review);
    void deleteReview(Long id);
    Optional<Review> getLatestReview();
}
