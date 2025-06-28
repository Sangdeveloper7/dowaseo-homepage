package com.withhelp.coomooz.data.entity.announcepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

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
    private String announcement_image_url; // 첨부 이미지
    @Column
    private String attachment_file_url;  // 첨부 파일
    @Column
    private Boolean is_pinned = false;   // 상단 고정 여부
    @Column
    private Boolean is_active = true;    // 활성화 여부
    @Column
    private Integer view_count = 0;      // 조회수
}
