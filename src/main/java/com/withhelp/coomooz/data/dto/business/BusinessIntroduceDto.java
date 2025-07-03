package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class BusinessIntroduceDto {
    Long uid; // 고유 uid
    String business_title; // 사업 소개
    String business_overview; // 사업 개요
    String business_model_title; // 비즈니스 모델 제목
    String business_model_content; // 비즈니스 모델 내용
    String business_model_image_url; // 비즈니스 모델 이미지 URL
    String market_analysis_title; // 시장 분석 제목
    String market_analysis_content; // 시장 분석 내용
    String market_analysis_image_url; // 시장 분석 이미지 URL
    String competitive_advantage_title; // 경쟁 우위 제목
    String competitive_advantage_content; // 경쟁 우위 내용
    Boolean is_active; // 활성화 여부

    public BusinessIntroduceDto(Long uid, String business_overview, String business_title, String business_model_title, String business_model_content, String business_model_image_url, String market_analysis_title, String market_analysis_image_url, String market_analysis_content, String competitive_advantage_title, String competitive_advantage_content, Boolean is_active) {
        this.uid = uid;
        this.business_overview = business_overview;
        this.business_title = business_title;
        this.business_model_title = business_model_title;
        this.business_model_content = business_model_content;
        this.business_model_image_url = business_model_image_url;
        this.market_analysis_title = market_analysis_title;
        this.market_analysis_image_url = market_analysis_image_url;
        this.market_analysis_content = market_analysis_content;
        this.competitive_advantage_title = competitive_advantage_title;
        this.competitive_advantage_content = competitive_advantage_content;
        this.is_active = is_active;
    }
}
