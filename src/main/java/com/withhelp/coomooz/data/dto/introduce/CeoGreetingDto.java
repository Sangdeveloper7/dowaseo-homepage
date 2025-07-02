package com.withhelp.coomooz.data.dto.introduce;

public class CeoGreetingDto {
    Long uid; // 고유 ID
    String ceo_name; // 대표 이름
    String ceo_content; // 대표 인사말 내용

    public CeoGreetingDto(Long uid, String ceo_name, String ceo_content) {
        this.uid = uid;
        this.ceo_name = ceo_name;
        this.ceo_content = ceo_content;
    }
}
