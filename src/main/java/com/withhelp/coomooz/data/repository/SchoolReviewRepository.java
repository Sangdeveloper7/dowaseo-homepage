package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.SchoolReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SchoolReviewRepository extends JpaRepository<SchoolReview, Long> {
    List<SchoolReview> findByVisibleTrue();
}
