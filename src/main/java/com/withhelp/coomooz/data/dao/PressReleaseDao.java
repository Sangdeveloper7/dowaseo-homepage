package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.PressRelease;

import java.util.List;
import java.util.Optional;

public interface PressReleaseDao {
    PressRelease createPressRelease(PressRelease pressRelease);
    Optional<PressRelease> getPressRelease(Long id);
    List<PressRelease> getAllPressReleases();
    PressRelease updatePressRelease(PressRelease pressRelease);
    void deletePressRelease(Long id);
    List<PressRelease> getVisiblePressReleases();
}
