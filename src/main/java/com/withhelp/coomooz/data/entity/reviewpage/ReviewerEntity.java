package com.withhelp.coomooz.data.entity.reviewpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ReviewerEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String satisfied_score; // 만족도
    @Column
    private String review_count; // 후기 개수
    @Column
    private String avg_score; // 평균 평점


    // kakao
    @Column
    private String reviewer_name;       // 후기 작성자명
    @Column
    private String reviewer_baby_age;   // 7세 자녀 부모
    @Column(columnDefinition = "TEXT")
    private String review_content;      // 후기 내용
    @Column
    private Integer rating;             // 별점 (1-5)
    @Column
    private LocalDate datetime;      // 날짜



}