package com.withhelp.coomooz.data.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BackgroundImageDto {
    private Long id;
    private String filename;
    private String filePath;
    private boolean active;
    private LocalDateTime createdAt;
}
