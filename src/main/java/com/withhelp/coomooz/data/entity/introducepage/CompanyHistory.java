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
@Builder
public class CompanyHistory extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String year; // 2024년
    @Column
    private String contnet; // 독서 챌린지 플랫폼 정식 출시
    @Column
    private String changed; // 교육부 인증 획득
    @Column
    private String accomplished; // 달성 항목

    @Column
    private String time; // 현재, 확장 성장 등등 어느 부분인지
}
