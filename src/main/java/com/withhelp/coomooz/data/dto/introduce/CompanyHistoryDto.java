package com.withhelp.coomooz.data.dto.introduce;

public class CompanyHistoryDto {
    Long uid; // 고유 ID
    String year; // 2024년
    String contnet; // 독서 챌린지 플랫폼 정식 출시
    String changed; // 교육부 인증 획득
    String accomplished; // 달성 항목
    String time; // 현재, 확장 성장 등 어느 부분인지

    public CompanyHistoryDto(Long uid, String year, String contnet, String changed, String accomplished, String time) {
        this.uid = uid;
        this.year = year;
        this.contnet = contnet;
        this.changed = changed;
        this.accomplished = accomplished;
        this.time = time;
    }
}
