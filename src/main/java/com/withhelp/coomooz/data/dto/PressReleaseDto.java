package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class PressReleaseDto {
    private Long id;
    private String companyName;
    private String title;
    private String content;
    private LocalDateTime releaseDate;
    private String link;
    private Integer viewCount;
    private boolean visible;
}
