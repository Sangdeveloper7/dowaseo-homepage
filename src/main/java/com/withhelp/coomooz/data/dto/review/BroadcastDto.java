package com.withhelp.coomooz.data.dto.review;

import java.time.LocalDate;

public class BroadcastDto {
    Long uid; // 고유 uid
    String news_title; // 언론 보도 제목
    String news_source; // 뉴스 출처
    String news_content; // 보도 내용
    Integer view_count; // 조회 수
    LocalDate news_date; // 날짜

    public BroadcastDto(Long uid, String news_title, String news_source, String news_content, LocalDate news_date, Integer view_count) {
        this.uid = uid;
        this.news_title = news_title;
        this.news_source = news_source;
        this.news_content = news_content;
        this.news_date = news_date;
        this.view_count = view_count;
    }
}
