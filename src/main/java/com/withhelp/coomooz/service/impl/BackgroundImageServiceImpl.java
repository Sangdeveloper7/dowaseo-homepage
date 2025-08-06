package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.BackgroundImageDao;
import com.withhelp.coomooz.data.entity.BackgroundImage;
import com.withhelp.coomooz.data.dto.BackgroundImageDto;
import com.withhelp.coomooz.service.BackgroundImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BackgroundImageServiceImpl implements BackgroundImageService {

    private final BackgroundImageDao backgroundImageDao;

    @Value("${image.upload.directory}") // application.properties에서 설정
    private String uploadDirectory;

    @Override
    @Transactional
    public BackgroundImageDto uploadImage(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("Failed to store empty file.");
        }

        String filename = file.getOriginalFilename();
        Path uploadPath = Paths.get(uploadDirectory);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        Path filePath = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), filePath);

        BackgroundImage image = BackgroundImage.builder()
                .filename(filename)
                .filePath("/photos/" + filename) // 프론트엔드에서 접근할 경로Nignx 에서는 /public/photos/가 아닌/photos/ 로 접근 
                .active(false) // 기본적으로 비활성화 상태로 업로드
                .createdAt(LocalDateTime.now())
                .build();

        return convertToDto(backgroundImageDao.save(image));
    }

    @Override
    public List<BackgroundImageDto> getAllImages() {
        return backgroundImageDao.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BackgroundImageDto setActiveImage(Long id) {
        // 기존 활성 이미지 비활성화
        backgroundImageDao.findActiveImage().ifPresent(activeImage -> {
            activeImage.setActive(false);
            backgroundImageDao.update(activeImage);
        });

        // 새 이미지 활성화
        BackgroundImage newActiveImage = backgroundImageDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        newActiveImage.setActive(true);
        return convertToDto(backgroundImageDao.update(newActiveImage));
    }

    @Override
    @Transactional
    public void deleteImage(Long id) {
        BackgroundImage imageToDelete = backgroundImageDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));

        // 파일 시스템에서 이미지 삭제
        Path filePath = Paths.get(uploadDirectory, imageToDelete.getFilename());
        try {
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            System.err.println("Failed to delete image file: " + filePath + ", " + e.getMessage());
            // 예외를 다시 던지거나 로깅할 수 있습니다.
        }

        // DB에서 이미지 정보 삭제
        backgroundImageDao.deleteById(id);
    }

    @Override
    public BackgroundImageDto getActiveImage() {
        return backgroundImageDao.findActiveImage()
                .map(this::convertToDto)
                .orElse(null);
    }

    @Override
    public List<String> getExistingImageFileNames() {
        Path uploadPath = Paths.get(uploadDirectory);
        if (!Files.exists(uploadPath)) {
            return List.of(); // Return empty list if directory doesn't exist
        }
        try (var stream = Files.list(uploadPath)) {
            return stream
                    .filter(Files::isRegularFile)
                    .map(path -> "/photos/" + path.getFileName().toString()) // Convert to web-accessible path
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Failed to list existing image files: " + e.getMessage());
            return List.of(); // Return empty list on error
        }
    }

    private BackgroundImageDto convertToDto(BackgroundImage image) {
        return BackgroundImageDto.builder()
                .id(image.getId())
                .filename(image.getFilename())
                .filePath(image.getFilePath())
                .active(image.isActive())
                .createdAt(image.getCreatedAt())
                .build();
    }
}
