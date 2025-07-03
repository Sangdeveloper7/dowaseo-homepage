package com.withhelp.coomooz.data.dto.announce;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class QnaDto {
    Long uid; // 고유 uid
    String qna_title; // Q&A 제목
    String qna_answer; // Q&A 답변
    Integer qna_count; // 조회 수

    public QnaDto(Long uid, String qna_title, String qna_answer, Integer qna_count, LocalDate qna_date) {
        this.uid = uid;
        this.qna_title = qna_title;
        this.qna_answer = qna_answer;
        this.qna_count = qna_count;
        this.qna_date = qna_date;
    }

    LocalDate qna_date; // 날짜
}
