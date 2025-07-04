package com.withhelp.coomooz.data.entity.adminpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class admin extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column(name = "admin_id", nullable = false, unique = true)
    private String admin_id;

    @Column(nullable = false)
    private String password;

    @Column(name = "admin_name")
    private String admin_name;

    @Column(name = "last_login_at")
    private LocalDateTime last_login_at;

}
