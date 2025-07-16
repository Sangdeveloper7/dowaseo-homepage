package com.withhelp.coomooz.data.repository;

import com.withhelp.coomooz.data.entity.PressRelease;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PressReleaseRepository extends JpaRepository<PressRelease, Long> {
    List<PressRelease> findByVisibleTrue();
}
