package com.withhelp.coomooz.data.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@MappedSuperclass // JPA 엔티티가 자식 엔티티에게 매핑정보 전달
@EntityListeners(AuditingEntityListener.class) // 엔티티를 DB에 적용하기 전후로 콜백요청 가능하게처리
public class BaseEntity {

    // 회사 정보 관련
    @Column
    private String company_name;        // "꾸무즈(COOMOOZ)"
    @Column
    private String company_slogan;      // "아이들의 독서 습관 형성을 위한 최고의 파트너"
    @Column
    private String logo_url;
    @Column
    private String favicon_url;

    // 연락처 정보
    @Column
    private String phone_number;        // "02-1234-5678"
    @Column
    private String email;             // "contact@coomooz.com"
    @Column
    private String address;           // "서울시 강남구 테헤란로 123"
    @Column
    private String customer_service;   // "1588-2024"

    // 메타 정보
    @Column
    private String meta_title;
    @Column
    private String meta_description;
    @Column
    private String copyright;         // "© 2024 꾸무즈(COOMOOZ). All rights reserved."

    @Column
    private LocalDateTime createdAt;
    @Column
    private LocalDateTime updatedAt;
}

