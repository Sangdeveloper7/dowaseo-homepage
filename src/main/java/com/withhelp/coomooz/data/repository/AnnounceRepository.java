package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.Announce;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AnnounceRepository extends JpaRepository<Announce, Long> {
    Optional<Announce> findTopByOrderByIdDesc();
}
