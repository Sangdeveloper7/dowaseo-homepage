package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class MainDto {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private Long backgroundImageId;
    private String backgroundImageFilePath;
}