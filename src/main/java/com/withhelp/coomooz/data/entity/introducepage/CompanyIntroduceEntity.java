package com.withhelp.coomooz.data.entity.introducepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "company_introduce")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CompanyIntroduceEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    //회사 소개 메인 섹션 부분
    @Column(columnDefinition = "TEXT")
    private String intro_title;
    @Column(columnDefinition = "TEXT")
    private String intro_content;
    @Column
    private String intro_image_url;

    //CEO 메세지
    @Column
    private String ceo_name;
    @Column
    private String ceo_position; // ceo 직책 Ex) 사장, 대표이사 등등
    @Column(columnDefinition = "TEXT")
    private String ceo_introduce;
    @Column
    private String ceo_image_url;

    // 조직도 & 팀 소개
    @Column
    private String organization_chart_url;

}
