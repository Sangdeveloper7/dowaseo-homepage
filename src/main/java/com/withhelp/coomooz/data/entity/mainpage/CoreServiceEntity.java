package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "core_service")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CoreServiceEntity extends BaseEntity { // 메인 페이지 핵심 기술 부분 Entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String service_title;       // 서비스 제목
    @Column(columnDefinition = "TEXT")
    private String service_description; // 서비스 설명
    @Column
    private String service_icon_url;    // 서비스 아이콘
    @Column
    private String service_image_url;   // 서비스 이미지
    @Column
    private Integer display_order;      // 표시 순서
}
