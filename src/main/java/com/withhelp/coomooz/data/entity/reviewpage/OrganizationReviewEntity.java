package com.withhelp.coomooz.data.entity.reviewpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class OrganizationReviewEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 기관 학교 도입 사례
    @Column
    private String organization_name;       // 후기 작성자명
    @Column
    private String organization_baby_age;   // 7세 자녀 부모
    @Column(columnDefinition = "TEXT")
    private String organization_content;      // 후기 내용
    @Column(columnDefinition = "TEXT")
    private String organization_manager_content;      // 후기 내용 대표
    @Column
    private String organization_manager_name; // 대표 이름
    @Column
    private LocalDate organization_datetime;      // 날짜
    @Column
    private Integer improve_percent; // 증가율
    @Column
    private Integer organization_rating_percent;             // 만족도 or 완료율
    @Column
    private Integer enter_count; // 참여 아동 수
}
