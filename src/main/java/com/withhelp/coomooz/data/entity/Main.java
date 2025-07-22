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
@Table(name = "main")
@EntityListeners(AuditingEntityListener.class)
public class Main {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = true) // 배경 이미지가 없을 수도 있으므로 nullable
    private Long backgroundImageId;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public Main(String content) {
        this.content = content;
    }

    public Main(String content, Long backgroundImageId) {
        this.content = content;
        this.backgroundImageId = backgroundImageId;
    }
}
