package com.withhelp.coomooz.data.dto.main;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@ToString
public class PartnerDto {
    Long uid; // 고유 ID
    String partner_investment_file_url; // 투자 제안서 파일 URL
    String partner_email; // 이메일
    String partner_phonenumber; // 전화번호
    String partner_location; // 주소

    public PartnerDto(Long uid, String partner_investment_file_url, String partner_email, String partner_phonenumber, String partner_location) {
        this.uid = uid;
        this.partner_investment_file_url = partner_investment_file_url;
        this.partner_email = partner_email;
        this.partner_phonenumber = partner_phonenumber;
        this.partner_location = partner_location;
    }
}
