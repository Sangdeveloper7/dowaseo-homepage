package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class QnaDto {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private Integer helpfulCount;
    private boolean visible;
}
