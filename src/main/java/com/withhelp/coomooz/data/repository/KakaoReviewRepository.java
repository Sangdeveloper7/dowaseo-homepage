package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.KakaoReview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KakaoReviewRepository extends JpaRepository<KakaoReview, Long> {
    Page<KakaoReview> findByVisibleTrue(Pageable pageable);
    Page<KakaoReview> findAll(Pageable pageable);
}
