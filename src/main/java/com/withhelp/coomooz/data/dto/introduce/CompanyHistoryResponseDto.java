package com.withhelp.coomooz.data.dto.introduce;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyHistoryResponseDto {
    private Long uid;
    private String year;
    private String contnet;
    private String changed;
    private String accomplished;
    private String time;
}
