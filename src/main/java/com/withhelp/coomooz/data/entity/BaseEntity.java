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

    // 시간 자동저장
    @Column
    private LocalDateTime createdAt;
    @Column
    private LocalDateTime updatedAt;

    // 이 버전 메인 페이지 활성화 여부
    @Column(columnDefinition = "BOOLEAN DEFAULT true") // 메인 페이지 보이는거/안보이는거 확인용 Flag Default값 True
    private Boolean status;
}

