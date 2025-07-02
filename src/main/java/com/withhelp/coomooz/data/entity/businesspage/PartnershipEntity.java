package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class PartnershipEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String titile; // 기술 개발 사업

    @Column
    private String small_title1; //  교육기관 협력
    @Column
    private String small_contnet1; // 전국 250개 초등학교 및 유치원과 파트너십 체결
    @Column
    private String small_sub1_content1; // 맞춤형 교육 프로그램 제공
    @Column
    private String small_sub1_content2;
    @Column
    private String small_sub1_content3;


    @Column
    private String small_title2; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet2; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공
    @Column
    private String small_sub2_content1; // 맞춤형 교육 프로그램 제공
    @Column
    private String small_sub2_content2;
    @Column
    private String small_sub2_content3;

    @Column
    private String small_title3; //  연령별 맞춤 콘텐츠
    @Column
    private String small_contnet3; // 3세부터 13세까지 아이의 발달 단계에 맞는 독서 콘텐츠 제공
    @Column
    private String small_sub3_content1; // 맞춤형 교육 프로그램 제공
    @Column
    private String small_sub3_content2;
    @Column
    private String small_sub3_content3;

}
