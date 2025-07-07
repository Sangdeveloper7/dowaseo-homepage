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


}
