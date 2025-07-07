package com.withhelp.coomooz.data.entity.adminpage;

import com.withhelp.coomooz.data.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "admin")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin extends BaseEntity {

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
