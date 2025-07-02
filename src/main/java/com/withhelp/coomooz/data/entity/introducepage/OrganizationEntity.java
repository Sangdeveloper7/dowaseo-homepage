package com.withhelp.coomooz.data.entity.introducepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class OrganizationEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String title; // 조직도 팀소개
    @Column
    private String content; // 전문성과 열정을 가진 팀원들이 함께합니다.

    // 경영진

    @Column
    private int staff_count; // 현 직원 수
}
