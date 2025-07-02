package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class FutureVisionDto {
    Long id; // 고유 ID
    String titile; // 독서 교육 사업
    String contnet; // AI 기반 맞춤형 독서 솔루션
    String tec_content; // 혁신 기술 내용
    String global; // 글로벌 확장
    String social_value; // 사회적 가치

    public FutureVisionDto(Long id, String titile, String tec_content, String contnet, String social_value, String global) {
        this.id = id;
        this.titile = titile;
        this.tec_content = tec_content;
        this.contnet = contnet;
        this.social_value = social_value;
        this.global = global;
    }
}
