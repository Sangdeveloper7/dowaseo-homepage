package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.SchoolReview;

import java.util.List;
import java.util.Optional;

public interface SchoolReviewDao {
    SchoolReview createReview(SchoolReview schoolReview);
    Optional<SchoolReview> getReview(Long id);
    List<SchoolReview> getAllReviews();
    SchoolReview updateReview(SchoolReview schoolReview);
    void deleteReview(Long id);
    List<SchoolReview> getVisibleReviews();
}
