package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.BackgroundImage;

import java.util.List;
import java.util.Optional;

public interface BackgroundImageDao {
    BackgroundImage save(BackgroundImage image);
    Optional<BackgroundImage> findById(Long id);
    List<BackgroundImage> findAll();
    void deleteById(Long id);
    Optional<BackgroundImage> findActiveImage();
    BackgroundImage update(BackgroundImage image);
    Optional<BackgroundImage> findByFilePath(String filePath);
}
