package com.withhelp.coomooz.data.dto.introduce;

public class OrganizationDto {
    Long uid; // 고유 ID
    String title; // 조직도 팀소개
    String content; // 전문성과 열정을 가진 팀원들이 함께합니다.
    int staff_count; // 현 직원 수

    public OrganizationDto(Long uid, String title, int staff_count, String content) {
        this.uid = uid;
        this.title = title;
        this.staff_count = staff_count;
        this.content = content;
    }
}
