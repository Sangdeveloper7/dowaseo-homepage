package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.KakaoReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KakaoReviewRepository extends JpaRepository<KakaoReview, Long> {
    List<KakaoReview> findByVisibleTrue();
}
