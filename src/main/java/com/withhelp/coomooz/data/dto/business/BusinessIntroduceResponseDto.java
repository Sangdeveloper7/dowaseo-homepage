package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessIntroduceResponseDto {
    private Long uid;
    private String business_title;
    private String business_overview;
    private String business_model_title;
    private String business_model_content;
    private String business_model_image_url;
    private String market_analysis_title;
    private String market_analysis_content;
    private String market_analysis_image_url;
    private String competitive_advantage_title;
    private String competitive_advantage_content;
    private Boolean is_active;
}
