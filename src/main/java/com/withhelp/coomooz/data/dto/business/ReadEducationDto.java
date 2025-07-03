package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class ReadEducationDto {
    Long uid; // 고유 uid
    String titile; // 독서 교육 사업
    String contnet; // AI 기반 맞춤형 독서 솔루션
    String small_title1; // 연령별 맞춤 콘텐츠 1
    String small_contnet1; // 세부 설명 1
    String small_title2; // 연령별 맞춤 콘텐츠 2
    String small_contnet2; // 세부 설명 2
    String small_title3; // 연령별 맞춤 콘텐츠 3
    String small_contnet3; // 세부 설명 3
    String enroll_count; // 등록 학생 수
    String content_count; // 도서 콘텐츠 수
    String study_end_percent; // 학습 완료율
    String satisfied_score; // 만족도 점수

    public ReadEducationDto(Long uid, String titile, String contnet, String small_title1, String small_contnet1, String small_title2, String small_contnet2, String study_end_percent, String satisfied_score, String enroll_count, String small_contnet3, String content_count, String small_title3) {
        this.uid = uid;
        this.titile = titile;
        this.contnet = contnet;
        this.small_title1 = small_title1;
        this.small_contnet1 = small_contnet1;
        this.small_title2 = small_title2;
        this.small_contnet2 = small_contnet2;
        this.study_end_percent = study_end_percent;
        this.satisfied_score = satisfied_score;
        this.enroll_count = enroll_count;
        this.small_contnet3 = small_contnet3;
        this.content_count = content_count;
        this.small_title3 = small_title3;
    }
}
