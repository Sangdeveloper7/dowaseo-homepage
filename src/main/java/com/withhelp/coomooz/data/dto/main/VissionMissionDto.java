package com.withhelp.coomooz.data.dto.main;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class VissionMissionDto {
    Long uid; // 고유 ID
    String section2_title; // 우리의 비전 & 미션
    String section2_content; // 꾸무즈가 추구하는 가치와
    String vision_title; // 비전 제목
    String vision_content; // 비전 내용
    String vision_content1; // 비전 세부 내용 1
    String vision_content2; // 비전 세부 내용 2
    String vision_content3; // 비전 세부 내용 3
    String mission_title; // 미션 제목
    String mission_content; // 미션 내용
    String mission_content1; // 미션 세부 내용 1
    String mission_content2; // 미션 세부 내용 2
    String mission_content3; // 미션 세부 내용 3

    public VissionMissionDto(Long uid, String section2_title, String section2_content, String vision_title, String vision_content, String vision_content1, String vision_content2, String vision_content3, String mission_title, String mission_content, String mission_content1, String mission_content2, String mission_content3) {
        this.uid = uid;
        this.section2_title = section2_title;
        this.section2_content = section2_content;
        this.vision_title = vision_title;
        this.vision_content = vision_content;
        this.vision_content1 = vision_content1;
        this.vision_content2 = vision_content2;
        this.vision_content3 = vision_content3;
        this.mission_title = mission_title;
        this.mission_content = mission_content;
        this.mission_content1 = mission_content1;
        this.mission_content2 = mission_content2;
        this.mission_content3 = mission_content3;
    }
}
