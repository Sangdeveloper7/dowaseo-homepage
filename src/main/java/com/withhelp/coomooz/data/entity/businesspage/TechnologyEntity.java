package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class TechnologyEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String titile; // 기술 개발 사업

    @Column
    private String small_title1; //  AI 엔진
    @Column
    private String small_contnet1; // 자연어 처리 및 학습 패턴 분석을 통한 지능형 교육 시스템

    @Column
    private String small_title2; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet2; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공

    @Column
    private String small_title3; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet3; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공

}
