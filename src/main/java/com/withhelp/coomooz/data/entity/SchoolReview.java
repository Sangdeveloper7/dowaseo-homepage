package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@Table(name = "school_review")
@EntityListeners(AuditingEntityListener.class)
public class SchoolReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String representativeName;

    @Column(nullable = false)
    private Integer targetCount;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String representativeReview;

    @Column(nullable = false)
    private Double readingIncreaseRate;

    @Column(nullable = false)
    private Double completionRate;

    @Column(nullable = false)
    private Integer studentCount;

    @Column(nullable = false)
    private boolean visible = false;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public SchoolReview(String name, String representativeName, Integer targetCount, String content, String representativeReview, Double readingIncreaseRate, Double completionRate, Integer studentCount, boolean visible) {
        this.name = name;
        this.representativeName = representativeName;
        this.targetCount = targetCount;
        this.content = content;
        this.representativeReview = representativeReview;
        this.readingIncreaseRate = readingIncreaseRate;
        this.completionRate = completionRate;
        this.studentCount = studentCount;
        this.visible = visible;
    }
}
