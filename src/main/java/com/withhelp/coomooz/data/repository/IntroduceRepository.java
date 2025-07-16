package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.Introduce;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IntroduceRepository extends JpaRepository<Introduce, Long> {
    Optional<Introduce> findTopByOrderByCreatedAtDesc();
}
