package com.withhelp.coomooz.data.dto.main;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class MainPageDto {
    Long uid; // 메인페이지 고유 ID
    String hero_title1; // 아이들의 독서 습관 형성을 위한
    String hero_title2; // 최고의 파트너
    String hero_subtitle; // 꾸무즈는...

    public MainPageDto(Long uid, String hero_title1, String hero_subtitle, String hero_title2) {
        this.uid = uid;
        this.hero_title1 = hero_title1;
        this.hero_subtitle = hero_subtitle;
        this.hero_title2 = hero_title2;
    }
}
