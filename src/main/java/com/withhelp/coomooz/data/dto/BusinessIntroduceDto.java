package com.withhelp.coomooz.data.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BusinessIntroduceDto {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
}
