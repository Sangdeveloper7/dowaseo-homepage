package com.withhelp.coomooz.data.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AnnounceDto {
    private Long id;
    private String content;
}
