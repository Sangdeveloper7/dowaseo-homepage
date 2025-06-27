package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Table(name="mainpage")
public class MainPage extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 히어로 섹션
    @Column(length = 500)
    private String hero_title;          // "아이들의 독서 습관 형성을 위한 최고의 파트너"

    @Lob
    private String hero_subtitle;       // "꾸무즈는 혁신적인 교육 기술을 통해..."

    private String hero_image_url;
    private String hero_button_text;
    private String hero_button_link;

    // 비전 & 미션
    @Column(length = 200)
    private String vision_title;

    @Lob
    private String vision_description;

    @Column(length = 200)
    private String mission_title;

    @Lob
    private String mission_description;

    // 주요 성과 (통계)
    private String users_count;         // "25K+"
    private String users_label;         // "누적 사용자"
    private String partners_count;      // "500+"
    private String partners_label;      // "제휴 기관"
    private String reading_time_count;  // "1M+"
    private String reading_time_label;  // "독서 시간"

    @Column(columnDefinition = "BOOLEAN DEFAULT true") // 메인 페이지 보이는거/안보이는거 확인용 Flag Default값 True
    private Boolean is_active;
}
