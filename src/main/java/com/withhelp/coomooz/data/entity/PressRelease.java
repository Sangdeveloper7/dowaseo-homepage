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
@Table(name = "press_release")
@EntityListeners(AuditingEntityListener.class)
public class PressRelease {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime releaseDate;

    @Column(nullable = false)
    private String link;

    @Column(nullable = false)
    private Integer viewCount = 0;

    @Column(nullable = false)
    private boolean visible = false;

    public PressRelease(String companyName, String title, String content, String link, boolean visible) {
        this.companyName = companyName;
        this.title = title;
        this.content = content;
        this.link = link;
        this.visible = visible;
    }
}
