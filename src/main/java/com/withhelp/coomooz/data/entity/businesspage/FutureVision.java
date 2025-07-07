package com.withhelp.coomooz.data.entity.businesspage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "future_vision")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FutureVision extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String titile; // 독서 교육 사업
    @Column
    private String contnet; // AI 기반 맞춤형 독서 솔루션

    @Column
    private String tec_content; // 혁신 기술 부분 AI와 AR/VR을 활용한 차세대 교육 솔루션 개발
    @Column
    private String global; // 글로벌 확장
    @Column
    private String social_value; // 사회적 가치
}
