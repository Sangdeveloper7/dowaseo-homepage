package com.withhelp.coomooz.service.impl;

import com.withhelp.coomooz.data.dao.KakaoReviewDao;
import com.withhelp.coomooz.data.dto.KakaoReviewDto;
import com.withhelp.coomooz.data.entity.KakaoReview;
import com.withhelp.coomooz.service.KakaoReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class KakaoReviewServiceImpl implements KakaoReviewService {

    private final KakaoReviewDao kakaoReviewDao;

    @Autowired
    public KakaoReviewServiceImpl(KakaoReviewDao kakaoReviewDao) {
        this.kakaoReviewDao = kakaoReviewDao;
    }

    @Override
    public KakaoReviewDto createReview(KakaoReviewDto kakaoReviewDto) {
        KakaoReview kakaoReview = new KakaoReview();
        kakaoReview.setCustomerName(kakaoReviewDto.getCustomerName());
        kakaoReview.setChildInfo(kakaoReviewDto.getChildInfo());
        kakaoReview.setContent(kakaoReviewDto.getContent());
        kakaoReview.setRating(kakaoReviewDto.getRating());
        kakaoReview.setVisible(kakaoReviewDto.isVisible());
        kakaoReview.setPhotoUrl(kakaoReviewDto.getPhotoUrl());

        KakaoReview savedReview = kakaoReviewDao.createReview(kakaoReview);

        return convertToDto(savedReview);
    }

    @Override
    public KakaoReviewDto getReview(Long id) {
        return kakaoReviewDao.getReview(id).map(this::convertToDto).orElse(null);
    }

    @Override
    public Page<KakaoReviewDto> getAllReviews(Pageable pageable) {
        return kakaoReviewDao.getAllReviews(pageable).map(this::convertToDto);
    }

    @Override
    public KakaoReviewDto updateReview(Long id, KakaoReviewDto kakaoReviewDto) {
        Optional<KakaoReview> optionalKakaoReview = kakaoReviewDao.getReview(id);
        if (optionalKakaoReview.isPresent()) {
            KakaoReview kakaoReview = optionalKakaoReview.get();
            kakaoReview.setCustomerName(kakaoReviewDto.getCustomerName());
            kakaoReview.setChildInfo(kakaoReviewDto.getChildInfo());
            kakaoReview.setContent(kakaoReviewDto.getContent());
            kakaoReview.setRating(kakaoReviewDto.getRating());
            kakaoReview.setVisible(kakaoReviewDto.isVisible());
            kakaoReview.setPhotoUrl(kakaoReviewDto.getPhotoUrl());
            KakaoReview updatedReview = kakaoReviewDao.updateReview(kakaoReview);
            return convertToDto(updatedReview);
        } else {
            return null;
        }
    }

    @Override
    public void deleteReview(Long id) {
        kakaoReviewDao.deleteReview(id);
    }

    @Override
    public Page<KakaoReviewDto> getVisibleReviews(Pageable pageable) {
        return kakaoReviewDao.getVisibleReviews(pageable).map(this::convertToDto);
    }

    @Override
    public KakaoReviewDto updateReviewVisibility(Long id, boolean visible) {
        Optional<KakaoReview> optionalKakaoReview = kakaoReviewDao.getReview(id);
        if (optionalKakaoReview.isPresent()) {
            KakaoReview kakaoReview = optionalKakaoReview.get();
            kakaoReview.setVisible(visible);
            KakaoReview updatedReview = kakaoReviewDao.updateReview(kakaoReview);
            return convertToDto(updatedReview);
        } else {
            return null;
        }
    }

    private KakaoReviewDto convertToDto(KakaoReview kakaoReview) {
        KakaoReviewDto dto = new KakaoReviewDto();
        dto.setId(kakaoReview.getId());
        dto.setCustomerName(kakaoReview.getCustomerName());
        dto.setChildInfo(kakaoReview.getChildInfo());
        dto.setContent(kakaoReview.getContent());
        dto.setCreatedAt(kakaoReview.getCreatedAt());
        dto.setRating(kakaoReview.getRating());
        dto.setVisible(kakaoReview.isVisible());
        if (kakaoReview.getPhotoUrl() != null && !kakaoReview.getPhotoUrl().isBlank()) {
   		 String fileName = kakaoReview.getPhotoUrl()
                     .substring(kakaoReview.getPhotoUrl().lastIndexOf("/") + 1);
    		dto.setPhotoUrl(fileName);
	} else {
    		dto.setPhotoUrl(null);
	}
        return dto;
    }
}
