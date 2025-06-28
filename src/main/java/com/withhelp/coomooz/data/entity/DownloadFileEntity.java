package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "download_files")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class DownloadFileEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String file_name;           // 파일명
    @Column
    private String file_description;    // 파일 설명
    @Column
    private String file_url;            // 파일 다운로드 URL
    @Column
    private String file_type;           // 파일 타입 (PDF, DOCX 등)
    @Column
    private String file_category;       // 파일 카테고리 (투자제안서, 회사소개서 등)
    @Column
    private Long file_size;             // 파일 크기 (bytes)
    @Column
    private Integer download_count = 0;  // 다운로드 횟수
    @Column
    private Boolean is_active = true;   // 활성화 여부
}
