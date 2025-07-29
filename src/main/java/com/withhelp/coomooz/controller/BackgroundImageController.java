package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.BackgroundImageDto;
import com.withhelp.coomooz.service.BackgroundImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/background-images")
@RequiredArgsConstructor
public class BackgroundImageController {

    private final BackgroundImageService backgroundImageService;

    @PostMapping("/upload")
    public ResponseEntity<BackgroundImageDto> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            BackgroundImageDto uploadedImage = backgroundImageService.uploadImage(file);
            return ResponseEntity.status(HttpStatus.CREATED).body(uploadedImage);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<BackgroundImageDto>> getAllImages() {
        return ResponseEntity.ok(backgroundImageService.getAllImages());
    }

    @PutMapping("/{id}/set-active")
    public ResponseEntity<BackgroundImageDto> setActiveImage(@PathVariable Long id) {
        BackgroundImageDto activeImage = backgroundImageService.setActiveImage(id);
        return activeImage != null ? ResponseEntity.ok(activeImage) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable Long id) {
        backgroundImageService.deleteImage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/active")
    public ResponseEntity<BackgroundImageDto> getActiveImage() {
        BackgroundImageDto activeImage = backgroundImageService.getActiveImage();
        return activeImage != null ? ResponseEntity.ok(activeImage) : ResponseEntity.notFound().build();
    }

    @GetMapping("/existing")
    public ResponseEntity<List<String>> getExistingImageFileNames() {
        return ResponseEntity.ok(backgroundImageService.getExistingImageFileNames());
    }
}
