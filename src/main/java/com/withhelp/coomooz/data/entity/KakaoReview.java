package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@Table(name = "kakao_review")
public class KakaoReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String childInfo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = true)
    private Float rating;

    @Column(nullable = false)
    private boolean visible = false;

    @Column
    private String photoUrl;

    public KakaoReview() {
    }

    public KakaoReview(String customerName, String childInfo, String content, Float rating, boolean visible) {
        this.customerName = customerName;
        this.childInfo = childInfo;
        this.content = content;
        this.rating = rating;
        this.visible = visible;
    }
}