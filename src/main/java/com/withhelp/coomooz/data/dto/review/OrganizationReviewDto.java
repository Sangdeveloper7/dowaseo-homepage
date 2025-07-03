package com.withhelp.coomooz.data.dto.review;

import java.time.LocalDate;

public class OrganizationReviewDto {
    Long uid; // 고유 uid
    String organization_name; // 기관명 또는 작성자명
    String organization_baby_age; // 자녀 나이 정보
    String organization_content; // 후기 내용
    String organization_manager_content; // 대표 의견 내용
    String organization_manager_name; // 대표 이름
    LocalDate organization_datetime; // 날짜
    Integer improve_percent; // 증가율
    Integer organization_rating_percent; // 만족도 or 완료율
    Integer enter_count; // 참여 아동 수

    public OrganizationReviewDto(Long uid, String organization_name, String organization_baby_age, String organization_content, String organization_manager_name, LocalDate organization_datetime, String organization_manager_content, Integer organization_rating_percent, Integer improve_percent, Integer enter_count) {
        this.uid = uid;
        this.organization_name = organization_name;
        this.organization_baby_age = organization_baby_age;
        this.organization_content = organization_content;
        this.organization_manager_name = organization_manager_name;
        this.organization_datetime = organization_datetime;
        this.organization_manager_content = organization_manager_content;
        this.organization_rating_percent = organization_rating_percent;
        this.improve_percent = improve_percent;
        this.enter_count = enter_count;
    }
}
