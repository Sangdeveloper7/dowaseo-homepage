package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "main_page")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MainPage extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long uid;

    // 메인 섹션 1
    @Column(columnDefinition = "TEXT")
    private String hero_title1;          // "아이들의 독서 습관 형성을 위한"
    @Column(columnDefinition = "TEXT")
    private String hero_title2;          // "최고의 파트너"
    @Column(columnDefinition = "TEXT")
    private String hero_subtitle;       // "꾸무즈는..."

    @Column
    private Boolean is_active = true;
//    // 비전 & 미션 섹션 2
//    @Column(columnDefinition = "TEXT")
//    private String section2_title; // 우리의 비전 & 미션
//    @Column(columnDefinition = "TEXT")
//    private String section2_content; // 꾸무즈가 추구하는 가치와
//
//    @Column(columnDefinition = "TEXT")
//    private String vision_title;
//    @Column(columnDefinition = "TEXT")
//    private String vision_content;
//    @Column(columnDefinition = "TEXT")
//    private String vision_emoji;
//    @Column(columnDefinition = "TEXT")
//    private String vision_content1;
//    @Column(columnDefinition = "TEXT")
//    private String vision_content2;
//    @Column(columnDefinition = "TEXT")
//    private String vision_content3;
//
//
//    @Column(columnDefinition = "TEXT")
//    private String mission_title;
//    @Column(columnDefinition = "TEXT")
//    private String mission_content;
//    @Column(columnDefinition = "TEXT")
//    private String mission_emoji;
//    @Column(columnDefinition = "TEXT")
//    private String mission_content1;
//    @Column(columnDefinition = "TEXT")
//    private String mission_content2;
//    @Column(columnDefinition = "TEXT")
//    private String mission_content3;
//
//    // 주요 성과 섹션 3
//    @Column
//    private String achievement_title; // 주요성과
//    @Column
//    private String achievement_content; // 꾸무즈가 이룬 성과와 ....
//    @Column
//    private String achievement_1_number; // "10,000+"
//    @Column
//    private String achievement_2_number; // 제휴기관
//    @Column
//    private String achievement_3_number; // 만족도
//    @Column
//    private String achievement_4_number; // 독서시간
//
//
//    // 핵심 서비스 섹션 4
//    @Column
//    private String service_title; // 핵심 서비스
//    @Column
//    private String service_content; //  꾸무즈가 제공하는 혁신적인 독서 교육 서비스를 소개합니다
//
//    @Column
//    private String service_1_emoji; // 이모지 Url
//    @Column
//    private String service_1_title; // 맞춤형 독서 교육
//    @Column
//    private String service_1_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
//    @Column
//    private String service_1_check_content1; // AI 기반 개인 맞춤 추천
//    @Column
//    private String service_1_check_content2; // 연령별 단계적 학습
//    @Column
//    private String service_1_check_content3; // 실시간 진도 관리
//
//    @Column
//    private String service_2_emoji; // 이모지 Url
//    @Column
//    private String service_2_title; // 맞춤형 독서 교육
//    @Column
//    private String service_2_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
//    @Column
//    private String service_2_check_content1; // AI 기반 개인 맞춤 추천
//    @Column
//    private String service_2_check_content2; // 연령별 단계적 학습
//    @Column
//    private String service_2_check_content3; // 실시간 진도 관리
//
//    @Column
//    private String service_3_emoji; // 이모지 Url
//    @Column
//    private String service_3_title; // 커뮤니티 & 챌린지
//    @Column
//    private String service_3_content; // 아이의 연령, 독서 수준, 관심사에 맞춘 개인 맞춤형 독서 콘텐츠와 학습 계획을 제공합니다.
//    @Column
//    private String service_3_check_content1; // AI 기반 개인 맞춤 추천
//    @Column
//    private String service_3_check_content2; // 연령별 단계적 학습
//    @Column
//    private String service_3_check_content3; // 실시간 진도 관리
//
//    // 파트너 섹션
//    @Column
//    private String partner_investment_file_url; // 투자 제안서 파일
//    @Column
//    private String partner_email; // 전화번호
//    @Column
//    private String partner_phonenumber; // 이메일
//    @Column
//    private String partner_location; // 주소

}
