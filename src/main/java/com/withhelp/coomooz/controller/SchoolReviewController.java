package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.SchoolReviewDto;
import com.withhelp.coomooz.service.SchoolReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school-reviews")
public class SchoolReviewController {

    private final SchoolReviewService schoolReviewService;

    @Autowired
    public SchoolReviewController(SchoolReviewService schoolReviewService) {
        this.schoolReviewService = schoolReviewService;
    }

    @PostMapping
    public ResponseEntity<SchoolReviewDto> createReview(@RequestBody SchoolReviewDto schoolReviewDto) {
        SchoolReviewDto createdReview = schoolReviewService.createReview(schoolReviewDto);
        return new ResponseEntity<>(createdReview, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SchoolReviewDto> getReview(@PathVariable Long id) {
        SchoolReviewDto review = schoolReviewService.getReview(id);
        return review != null ? new ResponseEntity<>(review, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<List<SchoolReviewDto>> getAllReviews() {
        List<SchoolReviewDto> reviews = schoolReviewService.getVisibleReviews(); // visible이 true인 리뷰만 반환
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<SchoolReviewDto>> getAllReviewsForAdmin() {
        List<SchoolReviewDto> reviews = schoolReviewService.getAllReviews(); // 모든 리뷰 반환 (관리자용)
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SchoolReviewDto> updateReview(@PathVariable Long id, @RequestBody SchoolReviewDto schoolReviewDto) {
        SchoolReviewDto updatedReview = schoolReviewService.updateReview(id, schoolReviewDto);
        return updatedReview != null ? new ResponseEntity<>(updatedReview, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        schoolReviewService.deleteReview(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/change/visible/{status}/{id}")
    public ResponseEntity<SchoolReviewDto> changeReviewVisibility(@PathVariable String status, @PathVariable Long id) {
        boolean visible = Boolean.parseBoolean(status);
        SchoolReviewDto updatedReview = schoolReviewService.updateReviewVisibility(id, visible);
        return updatedReview != null ? new ResponseEntity<>(updatedReview, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
