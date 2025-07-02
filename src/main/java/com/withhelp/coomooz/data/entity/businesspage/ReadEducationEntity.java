package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ReadEducationEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String titile; // 독서 교육 사업
    @Column
    private String contnet; // AI 기반 맞춤형 독서 솔루션

    @Column
    private String small_title1; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet1; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공

    @Column
    private String small_title2; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet2; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공

    @Column
    private String small_title3; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet3; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공

    @Column
    private String enroll_count; // 등록 학생 수
    @Column
    private String content_count; // 도서 컨텐츠 수
    @Column
    private String study_end_percent; // 학습 완료율
    @Column
    private String satisfied_score; // 만족도 점수


}
