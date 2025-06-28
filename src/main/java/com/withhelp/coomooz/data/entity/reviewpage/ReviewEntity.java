package com.withhelp.coomooz.data.entity.reviewpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ReviewEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String reviewer_name;       // 후기 작성자명
    @Column
    private String reviewer_position;   // 직책/소속
    @Column
    private String reviewer_image_url;  // 프로필 이미지
    @Column(columnDefinition = "TEXT")
    private String review_content;      // 후기 내용
    @Column
    private Integer rating;             // 별점 (1-5)
    @Column
    private String service_category;    // 서비스 분류
    @Column
    private Boolean is_featured = false; // 추천 후기 여부
    @Column
    private Boolean is_active = true;   // 활성화 여부
    @Column
    private Integer display_order;      // 표시 순서
}