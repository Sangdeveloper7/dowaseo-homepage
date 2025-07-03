package com.withhelp.coomooz.data.entity.adminpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class admin extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id 자동생성 Mainpage버전 확인용
    private Long uid;

    @Column
    private String admin_id;

    @Column
    private String password;

}
