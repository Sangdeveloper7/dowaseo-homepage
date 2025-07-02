package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class FactoryEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String titile; // 스마트 제조 시스템
    @Column
    private String location_size; // 위치 및 규모 경기도 수원시 영통구 소재 3,000㎡ 스마트 팩토리
    @Column
    private String quality_proof; // 품질 인증
    @Column
    private String capa; // 생산 능력

    @Column
    private String total_count; // 전체 인원
    @Column
    private String r_and_d_count; // R&D 인력
    @Column
    private String capa_count; // 생산 설비
    @Column
    private String quality_percent; // 품질 수준 99%
}
