package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SchoolReviewDto {
    private Long id;
    private String name;
    private String representativeName;
    private Integer targetCount;
    private String content;
    private String representativeReview;
    private Double readingIncreaseRate;
    private Double completionRate;
    private Integer studentCount;
    private LocalDateTime createdAt;
    private boolean visible;
}
