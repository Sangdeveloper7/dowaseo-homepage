package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.BackgroundImageDao;
import com.withhelp.coomooz.data.entity.BackgroundImage;
import com.withhelp.coomooz.data.repository.BackgroundImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BackgroundImageDaoImpl implements BackgroundImageDao {

    private final BackgroundImageRepository backgroundImageRepository;

    @Override
    public BackgroundImage save(BackgroundImage image) {
        return backgroundImageRepository.save(image);
    }

    @Override
    public Optional<BackgroundImage> findById(Long id) {
        return backgroundImageRepository.findById(id);
    }

    @Override
    public List<BackgroundImage> findAll() {
        return backgroundImageRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public void deleteById(Long id) {
        backgroundImageRepository.deleteById(id);
    }

    @Override
    public Optional<BackgroundImage> findActiveImage() {
        return backgroundImageRepository.findByActiveTrue();
    }

    @Override
    public BackgroundImage update(BackgroundImage image) {
        return backgroundImageRepository.save(image);
    }

    @Override
    public Optional<BackgroundImage> findByFilePath(String filePath) {
        return backgroundImageRepository.findByFilePath(filePath);
    }
}
