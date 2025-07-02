package com.withhelp.coomooz.data.entity.announcepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "announcements")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class AnnouncementEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String announcement_title;   // 공지사항 제목
    @Column(columnDefinition = "TEXT")
    private String announcement_content; // 공지사항 내용
    @Column
    private LocalDate announcement_date;  // 날짜
    @Column
    private Integer view_count; // 조회 수
    @Column
    private String announcement_tags;  // 태그 종류
}
