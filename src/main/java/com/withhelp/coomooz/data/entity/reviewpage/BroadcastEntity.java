package com.withhelp.coomooz.data.entity.reviewpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class BroadcastEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 언론 보도 자료
    @Column
    private String news_title; // 언론 보도 제목
    @Column
    private String news_source; // 뉴스 출처
    @Column(columnDefinition = "TEXT")
    private String news_content;      // 후기 내용
    @Column
    private Integer view_count; // 조회 수
    @Column
    private LocalDate news_date;  // 날짜
}
