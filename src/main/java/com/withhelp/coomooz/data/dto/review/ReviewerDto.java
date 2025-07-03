package com.withhelp.coomooz.data.dto.review;

import java.time.LocalDate;

public class ReviewerDto {
    Long uid; // 고유 uid
    String satisfied_score; // 만족도
    String review_count; // 후기 개수
    String avg_score; // 평균 평점
    String reviewer_name; // 후기 작성자명
    String reviewer_baby_age; // 자녀 나이 정보
    String review_content; // 후기 내용
    Integer rating; // 별점 (1-5)
    LocalDate datetime; // 날짜

    public ReviewerDto(Long uid, String satisfied_score, String review_count, String avg_score, String reviewer_name, String reviewer_baby_age, String review_content, Integer rating, LocalDate datetime) {
        this.uid = uid;
        this.satisfied_score = satisfied_score;
        this.review_count = review_count;
        this.avg_score = avg_score;
        this.reviewer_name = reviewer_name;
        this.reviewer_baby_age = reviewer_baby_age;
        this.review_content = review_content;
        this.rating = rating;
        this.datetime = datetime;
    }
}
