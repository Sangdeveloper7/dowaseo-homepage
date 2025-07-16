package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.ReviewDao;
import com.withhelp.coomooz.data.entity.Review;
import com.withhelp.coomooz.data.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ReviewDaoImpl implements ReviewDao {

    private final ReviewRepository reviewRepository;

    @Override
    public Optional<Review> getReview(Long id) {
        return reviewRepository.findById(id);
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Review saveReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    @Override
    public Optional<Review> getLatestReview() {
        return reviewRepository.findTopByOrderByCreatedAtDesc();
    }
}
