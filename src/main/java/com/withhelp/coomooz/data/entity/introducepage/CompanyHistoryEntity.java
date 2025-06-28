package com.withhelp.coomooz.data.entity.introducepage;


import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company_history")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CompanyHistoryEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String history_year;        // "2024"
    @Column
    private String history_month;       // "03" (선택사항)
    @Column(columnDefinition = "TEXT")
    private String history_content;     // 연혁 내용
    @Column
    private String history_image_url;   // 관련 이미지 (선택사항)
    @Column
    private Integer display_order;      // 표시 순서 (최신순/과거순) 0 : 과거순 / 1 : 최신순
}
