package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.BusinessIntroduce;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessIntroduceRepository extends JpaRepository<BusinessIntroduce, Long> {
    Optional<BusinessIntroduce> findTopByOrderByCreatedAtDesc();
}
