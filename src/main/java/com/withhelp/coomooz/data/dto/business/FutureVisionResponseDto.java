package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FutureVisionResponseDto {
    private Long uid;
    private String titile;
    private String contnet;
    private String tec_content;
    private String global;
    private String social_value;
}
