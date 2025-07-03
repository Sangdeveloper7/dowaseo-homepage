package com.withhelp.coomooz.data.dto.business;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString

public class PartnershipDto {
    Long uid; // 고유 uid
    String titile; // 기술 개발 사업
    String small_title1; // 교육기관 협력
    String small_contnet1; // 협력 설명 1
    String small_sub1_content1; // 맞춤형 교육 프로그램 제공 1
    String small_sub1_content2; // 세부 내용 2
    String small_sub1_content3; // 세부 내용 3
    String small_title2; // 연령별 맞춤 콘텐츠 2
    String small_contnet2; // 협력 설명 2
    String small_sub2_content1; // 맞춤형 교육 프로그램 제공 2
    String small_sub2_content2; // 세부 내용 2
    String small_sub2_content3; // 세부 내용 3
    String small_title3; // 연령별 맞춤 콘텐츠 3
    String small_contnet3; // 협력 설명 3
    String small_sub3_content1; // 맞춤형 교육 프로그램 제공 3
    String small_sub3_content2; // 세부 내용 2
    String small_sub3_content3; // 세부 내용 3

    public PartnershipDto(Long uid, String titile, String small_title1, String small_contnet1, String small_sub1_content1, String small_sub1_content2, String small_sub1_content3, String small_contnet2, String small_title2, String small_sub2_content1, String small_sub2_content2, String small_sub2_content3, String small_contnet3, String small_title3, String small_sub3_content2, String small_sub3_content1, String small_sub3_content3) {
        this.uid = uid;
        this.titile = titile;
        this.small_title1 = small_title1;
        this.small_contnet1 = small_contnet1;
        this.small_sub1_content1 = small_sub1_content1;
        this.small_sub1_content2 = small_sub1_content2;
        this.small_sub1_content3 = small_sub1_content3;
        this.small_contnet2 = small_contnet2;
        this.small_title2 = small_title2;
        this.small_sub2_content1 = small_sub2_content1;
        this.small_sub2_content2 = small_sub2_content2;
        this.small_sub2_content3 = small_sub2_content3;
        this.small_contnet3 = small_contnet3;
        this.small_title3 = small_title3;
        this.small_sub3_content2 = small_sub3_content2;
        this.small_sub3_content1 = small_sub3_content1;
        this.small_sub3_content3 = small_sub3_content3;
    }
}
