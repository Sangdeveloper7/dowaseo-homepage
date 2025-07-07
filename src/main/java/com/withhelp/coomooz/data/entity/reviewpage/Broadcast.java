package com.withhelp.coomooz.data.entity.reviewpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "broadcast")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Broadcast extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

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
