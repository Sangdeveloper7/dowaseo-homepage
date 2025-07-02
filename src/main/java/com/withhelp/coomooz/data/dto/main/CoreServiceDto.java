package com.withhelp.coomooz.data.dto.main;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class CoreServiceDto {
    Long uid; // 고유 ID
    String service_title; // 핵심 서비스
    String service_content; // 꾸무즈가 제공하는 혁신적인 독서 교육 서비스 소개

    String service_1_title; // 맞춤형 독서 교육
    String service_1_content; // 개인 맞춤형 독서 콘텐츠와 학습 계획 설명
    String service_1_check_content1; // AI 기반 개인 맞춤 추천
    String service_1_check_content2; // 연령별 단계적 학습
    String service_1_check_content3; // 실시간 진도 관리

    public CoreServiceDto(String service_1_title, Long uid, String service_title, String service_content, String service_3_check_content3, String service_3_check_content2, String service_3_check_content1, String service_3_content, String service_2_check_content3, String service_3_title, String service_2_check_content2, String service_2_check_content1, String service_2_content, String service_2_title, String service_1_check_content3, String service_1_check_content2, String service_1_content, String service_1_check_content1) {
        this.service_1_title = service_1_title;
        this.uid = uid;
        this.service_title = service_title;
        this.service_content = service_content;
        this.service_3_check_content3 = service_3_check_content3;
        this.service_3_check_content2 = service_3_check_content2;
        this.service_3_check_content1 = service_3_check_content1;
        this.service_3_content = service_3_content;
        this.service_2_check_content3 = service_2_check_content3;
        this.service_3_title = service_3_title;
        this.service_2_check_content2 = service_2_check_content2;
        this.service_2_check_content1 = service_2_check_content1;
        this.service_2_content = service_2_content;
        this.service_2_title = service_2_title;
        this.service_1_check_content3 = service_1_check_content3;
        this.service_1_check_content2 = service_1_check_content2;
        this.service_1_content = service_1_content;
        this.service_1_check_content1 = service_1_check_content1;
    }

    String service_2_title; // 맞춤형 독서 교육
    String service_2_content; // 개인 맞춤형 독서 콘텐츠와 학습 계획 설명
    String service_2_check_content1; // AI 기반 개인 맞춤 추천
    String service_2_check_content2; // 연령별 단계적 학습
    String service_2_check_content3; // 실시간 진도 관리

    String service_3_title; // 커뮤니티 & 챌린지
    String service_3_content; // 개인 맞춤형 독서 콘텐츠와 학습 계획 설명
    String service_3_check_content1; // AI 기반 개인 맞춤 추천
    String service_3_check_content2; // 연령별 단계적 학습
    String service_3_check_content3; // 실시간 진도 관리
}
