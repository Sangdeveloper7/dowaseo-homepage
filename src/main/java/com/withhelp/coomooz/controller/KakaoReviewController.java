package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.KakaoReviewDto;
import com.withhelp.coomooz.service.KakaoReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kakao-reviews")
public class KakaoReviewController {

    private final KakaoReviewService kakaoReviewService;

    @Autowired
    public KakaoReviewController(KakaoReviewService kakaoReviewService) {
        this.kakaoReviewService = kakaoReviewService;
    }

    @PostMapping
    public ResponseEntity<KakaoReviewDto> createReview(@RequestBody KakaoReviewDto kakaoReviewDto) {
        KakaoReviewDto createdReview = kakaoReviewService.createReview(kakaoReviewDto);
        return new ResponseEntity<>(createdReview, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<KakaoReviewDto> getReview(@PathVariable Long id) {
        KakaoReviewDto review = kakaoReviewService.getReview(id);
        return review != null ? new ResponseEntity<>(review, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<Page<KakaoReviewDto>> getAllReviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<KakaoReviewDto> reviews = kakaoReviewService.getVisibleReviews(pageable);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<Page<KakaoReviewDto>> getAllReviewsForAdmin(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<KakaoReviewDto> reviews = kakaoReviewService.getAllReviews(pageable);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<KakaoReviewDto> updateReview(@PathVariable Long id, @RequestBody KakaoReviewDto kakaoReviewDto) {
        KakaoReviewDto updatedReview = kakaoReviewService.updateReview(id, kakaoReviewDto);
        return updatedReview != null ? new ResponseEntity<>(updatedReview, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        kakaoReviewService.deleteReview(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/change/visible/{status}/{id}")
    public ResponseEntity<KakaoReviewDto> changeReviewVisibility(@PathVariable String status, @PathVariable Long id) {
        boolean visible = Boolean.parseBoolean(status);
        KakaoReviewDto updatedReview = kakaoReviewService.updateReviewVisibility(id, visible);
        return updatedReview != null ? new ResponseEntity<>(updatedReview, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
