package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    Optional<Review> findTopByOrderByCreatedAtDesc();
}