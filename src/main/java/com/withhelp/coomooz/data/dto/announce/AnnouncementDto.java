package com.withhelp.coomooz.data.dto.announce;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class AnnouncementDto {
    Long uid; // 고유 ID
    String announcement_title; // 공지사항 제목
    String announcement_content; // 공지사항 내용
    LocalDate announcement_date; // 날짜
    Integer view_count; // 조회 수
    String announcement_tags; // 태그

    public AnnouncementDto(Long uid, String announcement_title, String announcement_content, LocalDate announcement_date, Integer view_count, String announcement_tags) {
        this.uid = uid;
        this.announcement_title = announcement_title;
        this.announcement_content = announcement_content;
        this.announcement_date = announcement_date;
        this.view_count = view_count;
        this.announcement_tags = announcement_tags;
    }
}
