package com.withhelp.coomooz.service;

import com.withhelp.coomooz.data.dto.BackgroundImageDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface BackgroundImageService {
    BackgroundImageDto uploadImage(MultipartFile file) throws IOException;
    List<BackgroundImageDto> getAllImages();
    BackgroundImageDto setActiveImage(Long id);
    void deleteImage(Long id);
    BackgroundImageDto getActiveImage();
    List<String> getExistingImageFileNames();
}
