package com.withhelp.coomooz.data.entity.introducepage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class LocationEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column
    private String location; // 주소
    @Column
    private String phone_number; // 전화번호
    @Column
    private String email; // 이메일
//
//    @Column
//    private String bus_number; // 버스 노선 번호
//    @Column
//    private String bus_stop; // 버스 하차 정류장
//

}
