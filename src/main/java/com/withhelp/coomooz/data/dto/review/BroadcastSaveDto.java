package com.withhelp.coomooz.data.dto.review;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BroadcastSaveDto {
    private String news_title;
    private String news_source;
    private String news_content;
}
