package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class VissonMissionEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long uid;


    // 비전 & 미션 섹션 2
    @Column(columnDefinition = "TEXT")
    private String section2_title; // 우리의 비전 & 미션
    @Column(columnDefinition = "TEXT")
    private String section2_content; // 꾸무즈가 추구하는 가치와

    @Column(columnDefinition = "TEXT")
    private String vision_title;
    @Column(columnDefinition = "TEXT")
    private String vision_content;
    @Column(columnDefinition = "TEXT")
    private String vision_emoji;
    @Column(columnDefinition = "TEXT")
    private String vision_content1;
    @Column(columnDefinition = "TEXT")
    private String vision_content2;
    @Column(columnDefinition = "TEXT")
    private String vision_content3;


    @Column(columnDefinition = "TEXT")
    private String mission_title;
    @Column(columnDefinition = "TEXT")
    private String mission_content;
    @Column(columnDefinition = "TEXT")
    private String mission_emoji;
    @Column(columnDefinition = "TEXT")
    private String mission_content1;
    @Column(columnDefinition = "TEXT")
    private String mission_content2;
    @Column(columnDefinition = "TEXT")
    private String mission_content3;

    @Column
    private Boolean is_active = true;
}
