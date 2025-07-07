package com.withhelp.coomooz.data.dto.announce;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnnouncementSaveDto {
    private String announcement_title;
    private String announcement_content;
    private String announcement_tags;
}
