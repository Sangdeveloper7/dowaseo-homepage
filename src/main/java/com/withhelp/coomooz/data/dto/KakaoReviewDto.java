package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class KakaoReviewDto {
    private Long id;
    private String customerName;
    private String childInfo;
    private String content;
    private LocalDateTime createdAt;
    private Float rating;
    private boolean visible;
    private String photoUrl;
}
