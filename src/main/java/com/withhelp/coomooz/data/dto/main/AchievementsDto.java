package com.withhelp.coomooz.data.dto.main;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class AchievementsDto {
    Long uid; // 고유 ID
    String achievement_title; // 주요성과
    String achievement_content; // 꾸무즈가 이룬 성과 내용
    String achievement_1_number; // 10,000+ (누적 지표)
    String achievement_2_number; // 제휴기관 수
    String achievement_3_number; // 만족도
    String achievement_4_number; // 독서시간

    public AchievementsDto(Long uid, String achievement_title, String achievement_4_number, String achievement_1_number, String achievement_content, String achievement_2_number, String achievement_3_number) {
        this.uid = uid;
        this.achievement_title = achievement_title;
        this.achievement_4_number = achievement_4_number;
        this.achievement_1_number = achievement_1_number;
        this.achievement_content = achievement_content;
        this.achievement_2_number = achievement_2_number;
        this.achievement_3_number = achievement_3_number;
    }
}
