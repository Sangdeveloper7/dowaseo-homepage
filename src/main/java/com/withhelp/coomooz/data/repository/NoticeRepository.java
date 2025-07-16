package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.Notice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoticeRepository extends JpaRepository<Notice, Long> {
}
