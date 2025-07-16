package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.SchoolReviewDao;
import com.withhelp.coomooz.data.entity.SchoolReview;
import com.withhelp.coomooz.data.repository.SchoolReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolReviewDaoImpl implements SchoolReviewDao {

    private final SchoolReviewRepository schoolReviewRepository;

    @Autowired
    public SchoolReviewDaoImpl(SchoolReviewRepository schoolReviewRepository) {
        this.schoolReviewRepository = schoolReviewRepository;
    }

    @Override
    public SchoolReview createReview(SchoolReview schoolReview) {
        return schoolReviewRepository.save(schoolReview);
    }

    @Override
    public Optional<SchoolReview> getReview(Long id) {
        return schoolReviewRepository.findById(id);
    }

    @Override
    public List<SchoolReview> getAllReviews() {
        return schoolReviewRepository.findAll();
    }

    @Override
    public SchoolReview updateReview(SchoolReview schoolReview) {
        return schoolReviewRepository.save(schoolReview);
    }

    @Override
    public void deleteReview(Long id) {
        schoolReviewRepository.deleteById(id);
    }

    @Override
    public List<SchoolReview> getVisibleReviews() {
        return schoolReviewRepository.findByVisibleTrue();
    }
}
