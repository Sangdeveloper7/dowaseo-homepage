package com.withhelp.coomooz.data.dto.review;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BroadcastResponseDto {
    private Long uid;
    private String news_title;
    private String news_source;
    private String news_content;
    private Integer view_count;
    private LocalDate news_date;
}
