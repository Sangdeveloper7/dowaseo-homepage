package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "main_page")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class MainPage extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long id;

    // 메인 히어로 섹션
    @Column(columnDefinition = "TEXT")
    private String hero_title;          // "아이들의 독서 습관 형성을 위한 최고의 파트너"
    @Column(columnDefinition = "TEXT")
    private String hero_subtitle;       // "꾸무즈는..."
    @Column
    private String hero_image_url;  // 이미지 url

    // 비전 & 미션
    @Column(columnDefinition = "TEXT")
    private String vision_title;
    @Column(columnDefinition = "TEXT")
    private String vision_content;
    @Column(columnDefinition = "TEXT")
    private String mission_title;
    @Column(columnDefinition = "TEXT")
    private String mission_content;

    // 주요 성과 섹션
    @Column
    private String achievement_1_number; // "10,000+"
    @Column
    private String achievement_2_number;
    @Column
    private String achievement_3_number;
    @Column
    private String achievement_4_number;

    // 파트너 섹션
    @Column(columnDefinition = "TEXT")
    private String partner_title;       // "파트너를 찾고 있습니다"
    @Column(columnDefinition = "TEXT")
    private String partner_content;
    @Column
    private String investment_proposal_file_url; // 투자제안서 다운로드 파일

    // 이 버전 메인 페이지 활성화 여부
    @Column(columnDefinition = "BOOLEAN DEFAULT true") // 메인 페이지 보이는거/안보이는거 확인용 Flag Default값 True
    private Boolean is_active;
}
