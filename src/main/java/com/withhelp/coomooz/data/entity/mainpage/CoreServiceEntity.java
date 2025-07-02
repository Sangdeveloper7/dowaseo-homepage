package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "core_service")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CoreServiceEntity extends BaseEntity { // 메인 페이지 핵심 기술 부분 Entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    // 핵심 서비스 섹션 4
    @Column
    private String service_title; // 핵심 서비스
    @Column
    private String service_content; //  꾸무즈가 제공하는 혁신적인 독서 교육 서비스를 소개합니다

//    @Column
//    private String service_1_emoji; // 이모지 Url
    @Column
    private String service_1_title; // 맞춤형 독서 교육
    @Column
    private String service_1_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
    @Column
    private String service_1_check_content1; // AI 기반 개인 맞춤 추천
    @Column
    private String service_1_check_content2; // 연령별 단계적 학습
    @Column
    private String service_1_check_content3; // 실시간 진도 관리

//    @Column
//    private String service_2_emoji; // 이모지 Url
    @Column
    private String service_2_title; // 맞춤형 독서 교육
    @Column
    private String service_2_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
    @Column
    private String service_2_check_content1; // AI 기반 개인 맞춤 추천
    @Column
    private String service_2_check_content2; // 연령별 단계적 학습
    @Column
    private String service_2_check_content3; // 실시간 진도 관리

//    @Column
//    private String service_3_emoji; // 이모지 Url
    @Column
    private String service_3_title; // 커뮤니티 & 챌린지
    @Column
    private String service_3_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
    @Column
    private String service_3_check_content1; // AI 기반 개인 맞춤 추천
    @Column
    private String service_3_check_content2; // 연령별 단계적 학습
    @Column
    private String service_3_check_content3; // 실시간 진도 관리

    @Column
    private Boolean is_active = true;
}
