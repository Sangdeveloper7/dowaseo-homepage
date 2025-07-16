package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.Main;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MainRepository extends JpaRepository<Main, Long> {
    @Query(value = "SELECT * FROM main ORDER BY id DESC LIMIT 1", nativeQuery = true)
    Optional<Main> findLatestMainContent();
}
