package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "background_image")
public class BackgroundImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String filename; // e.g., photo1.jpeg

    @Column(nullable = false)
    private String filePath; // e.g., /photos/photo1.jpeg (relative path for frontend)

    @Column(nullable = false)
    private boolean active; // Is this the currently selected background?

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
