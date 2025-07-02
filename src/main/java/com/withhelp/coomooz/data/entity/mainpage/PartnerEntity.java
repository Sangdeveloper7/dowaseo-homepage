package com.withhelp.coomooz.data.entity.mainpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class PartnerEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long uid;

    // 파트너 섹션
    @Column
    private String partner_investment_file_url; // 투자 제안서 파일
    @Column
    private String partner_email; // 전화번호
    @Column
    private String partner_phonenumber; // 이메일
    @Column
    private String partner_location; // 주소

    @Column
    private Boolean is_active = true;
}
