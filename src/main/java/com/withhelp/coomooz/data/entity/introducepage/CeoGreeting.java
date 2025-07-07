package com.withhelp.coomooz.data.entity.introducepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ceo_greeting")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CeoGreeting extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String ceo_name;
    @Column(columnDefinition = "TEXT")
    private String ceo_content; // "꾸무즈는 단순한 제품을 넘어, 아이들의 미래를 바꾸는 혁신입니다. 독서는 모든 학습의 기초이며, 창의성과 사고력의 원동력입니다. 저희는 기술과 교육의 만남을 통해 아이들이 자연스럽게 책을 사랑하게 되는 환경을 만들고 있습니다. 꾸무즈와 함께 아이들의 밝은 미래를 그려나가겠습니다."


}
