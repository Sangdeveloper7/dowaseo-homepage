package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.SchoolReviewDao;
import com.withhelp.coomooz.data.dto.SchoolReviewDto;
import com.withhelp.coomooz.data.entity.SchoolReview;
import com.withhelp.coomooz.service.SchoolReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SchoolReviewServiceImpl implements SchoolReviewService {

    private final SchoolReviewDao schoolReviewDao;

    @Autowired
    public SchoolReviewServiceImpl(SchoolReviewDao schoolReviewDao) {
        this.schoolReviewDao = schoolReviewDao;
    }

    @Override
    public SchoolReviewDto createReview(SchoolReviewDto schoolReviewDto) {
        SchoolReview schoolReview = new SchoolReview();
        schoolReview.setName(schoolReviewDto.getName());
        schoolReview.setRepresentativeName(schoolReviewDto.getRepresentativeName());
        schoolReview.setTargetCount(schoolReviewDto.getTargetCount());
        schoolReview.setContent(schoolReviewDto.getContent());
        schoolReview.setRepresentativeReview(schoolReviewDto.getRepresentativeReview());
        schoolReview.setReadingIncreaseRate(schoolReviewDto.getReadingIncreaseRate());
        schoolReview.setCompletionRate(schoolReviewDto.getCompletionRate());
        schoolReview.setStudentCount(schoolReviewDto.getStudentCount());
        schoolReview.setVisible(schoolReviewDto.isVisible());

        SchoolReview savedReview = schoolReviewDao.createReview(schoolReview);

        return convertToDto(savedReview);
    }

    @Override
    public SchoolReviewDto getReview(Long id) {
        return schoolReviewDao.getReview(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public List<SchoolReviewDto> getAllReviews() {
        return schoolReviewDao.getAllReviews().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public SchoolReviewDto updateReview(Long id, SchoolReviewDto schoolReviewDto) {
        Optional<SchoolReview> optionalSchoolReview = schoolReviewDao.getReview(id);
        if (optionalSchoolReview.isPresent()) {
            SchoolReview schoolReview = optionalSchoolReview.get();
            schoolReview.setName(schoolReviewDto.getName());
            schoolReview.setRepresentativeName(schoolReviewDto.getRepresentativeName());
            schoolReview.setTargetCount(schoolReviewDto.getTargetCount());
            schoolReview.setContent(schoolReviewDto.getContent());
            schoolReview.setRepresentativeReview(schoolReviewDto.getRepresentativeReview());
            schoolReview.setReadingIncreaseRate(schoolReviewDto.getReadingIncreaseRate());
            schoolReview.setCompletionRate(schoolReviewDto.getCompletionRate());
            schoolReview.setStudentCount(schoolReviewDto.getStudentCount());
            schoolReview.setVisible(schoolReviewDto.isVisible());
            SchoolReview updatedReview = schoolReviewDao.updateReview(schoolReview);
            return convertToDto(updatedReview);
        } else {
            return null;
        }
    }

    @Override
    public void deleteReview(Long id) {
        schoolReviewDao.deleteReview(id);
    }

    @Override
    public List<SchoolReviewDto> getVisibleReviews() {
        return schoolReviewDao.getVisibleReviews().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public SchoolReviewDto updateReviewVisibility(Long id, boolean visible) {
        Optional<SchoolReview> optionalSchoolReview = schoolReviewDao.getReview(id);
        if (optionalSchoolReview.isPresent()) {
            SchoolReview schoolReview = optionalSchoolReview.get();
            schoolReview.setVisible(visible);
            SchoolReview updatedReview = schoolReviewDao.updateReview(schoolReview);
            return convertToDto(updatedReview);
        } else {
            return null;
        }
    }

    private SchoolReviewDto convertToDto(SchoolReview schoolReview) {
        SchoolReviewDto dto = new SchoolReviewDto();
        dto.setId(schoolReview.getId());
        dto.setName(schoolReview.getName());
        dto.setRepresentativeName(schoolReview.getRepresentativeName());
        dto.setTargetCount(schoolReview.getTargetCount());
        dto.setContent(schoolReview.getContent());
        dto.setRepresentativeReview(schoolReview.getRepresentativeReview());
        dto.setReadingIncreaseRate(schoolReview.getReadingIncreaseRate());
        dto.setCompletionRate(schoolReview.getCompletionRate());
        dto.setStudentCount(schoolReview.getStudentCount());
        dto.setCreatedAt(schoolReview.getCreatedAt());
        dto.setVisible(schoolReview.isVisible());
        return dto;
    }
}
