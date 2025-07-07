package com.withhelp.coomooz.data.dto.main;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementsResponseDto {
    private Long uid;
    private String achievement_title;
    private String achievement_content;
    private String achievement_1_number;
    private String achievement_2_number;
    private String achievement_3_number;
    private String achievement_4_number;
}
