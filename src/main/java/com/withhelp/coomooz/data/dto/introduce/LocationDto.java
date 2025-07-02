package com.withhelp.coomooz.data.dto.introduce;

public class LocationDto {
    Long uid; // 고유 ID
    String location; // 주소
    String phone_number; // 전화번호
    String email; // 이메일

    public LocationDto(String location, Long uid, String phone_number, String email) {
        this.location = location;
        this.uid = uid;
        this.phone_number = phone_number;
        this.email = email;
    }
}
