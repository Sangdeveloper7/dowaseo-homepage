package com.withhelp.coomooz.data.dto.introduce;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CeoGreetingResponseDto {
    private Long uid;
    private String ceo_name;
    private String ceo_content;
}
