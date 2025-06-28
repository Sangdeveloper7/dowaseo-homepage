package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "business_introduce")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BusinessIntroduceEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String business_title;      // "사업 소개"
    @Column(columnDefinition = "TEXT")
    private String business_overview;   // 사업 개요
//    @Column
//    private String business_image_url;

    // 비즈니스 모델
    @Column(columnDefinition = "TEXT")
    private String business_model_title;
    @Column(columnDefinition = "TEXT")
    private String business_model_content;
    @Column
    private String business_model_image_url;

    // 시장 분석
    @Column(columnDefinition = "TEXT")
    private String market_analysis_title;
    @Column(columnDefinition = "TEXT")
    private String market_analysis_content;
    @Column
    private String market_analysis_image_url;

    // 경쟁 우위
    @Column(columnDefinition = "TEXT")
    private String competitive_advantage_title;
    @Column(columnDefinition = "TEXT")
    private String competitive_advantage_content;

    @Column
    private Boolean is_active = true;
}