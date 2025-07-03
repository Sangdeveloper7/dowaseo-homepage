package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class TechnologyDto {
    Long uid; // 고유 uid
    String titile; // 기술 개발 사업
    String small_title1; // AI 엔진
    String small_contnet1; // 지능형 교육 시스템 설명
    String small_title2; // 연령별 맞춤 콘텐츠 2
    String small_contnet2; // 세부 설명 2
    String small_title3; // 연령별 맞춤 콘텐츠 3

    public TechnologyDto(Long uid, String titile, String small_contnet1, String small_contnet3, String small_title2, String small_contnet2, String small_title3, String small_title1) {
        this.uid = uid;
        this.titile = titile;
        this.small_contnet1 = small_contnet1;
        this.small_contnet3 = small_contnet3;
        this.small_title2 = small_title2;
        this.small_contnet2 = small_contnet2;
        this.small_title3 = small_title3;
        this.small_title1 = small_title1;
    }

    String small_contnet3; // 세부 설명 3
}
