package com.withhelp.coomooz.data.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AnnounceDto {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
}
