package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.BackgroundImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface BackgroundImageRepository extends JpaRepository<BackgroundImage, Long> {
    Optional<BackgroundImage> findByActiveTrue();
    List<BackgroundImage> findAllByOrderByCreatedAtDesc();
    Optional<BackgroundImage> findByFilePath(String filePath);
}
