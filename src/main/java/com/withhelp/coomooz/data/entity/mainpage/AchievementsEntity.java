package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class AchievementsEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long uid;

    // 주요 성과 섹션 3
    @Column
    private String achievement_title; // 주요성과
    @Column
    private String achievement_content; // 꾸무즈가 이룬 성과와 ....
    @Column
    private String achievement_1_number; // "10,000+"
    @Column
    private String achievement_2_number; // 제휴기관
    @Column
    private String achievement_3_number; // 만족도
    @Column
    private String achievement_4_number; // 독서시간

    @Column
    private Boolean is_active = true;
}

