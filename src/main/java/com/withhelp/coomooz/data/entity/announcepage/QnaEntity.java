package com.withhelp.coomooz.data.entity.announcepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class QnaEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Q&A
    @Column
    private String qna_title;
    @Column
    private String qna_answer;
    @Column
    private Integer qna_count; // 조회 수
    @Column
    private LocalDate qna_date;  // 날짜
}
