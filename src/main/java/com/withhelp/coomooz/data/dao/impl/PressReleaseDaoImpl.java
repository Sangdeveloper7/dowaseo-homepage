package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.PressReleaseDao;
import com.withhelp.coomooz.data.entity.PressRelease;
import com.withhelp.coomooz.data.repository.PressReleaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PressReleaseDaoImpl implements PressReleaseDao {

    private final PressReleaseRepository pressReleaseRepository;

    @Autowired
    public PressReleaseDaoImpl(PressReleaseRepository pressReleaseRepository) {
        this.pressReleaseRepository = pressReleaseRepository;
    }

    @Override
    public PressRelease createPressRelease(PressRelease pressRelease) {
        return pressReleaseRepository.save(pressRelease);
    }

    @Override
    public Optional<PressRelease> getPressRelease(Long id) {
        return pressReleaseRepository.findById(id);
    }

    @Override
    public List<PressRelease> getAllPressReleases() {
        return pressReleaseRepository.findAll();
    }

    @Override
    public PressRelease updatePressRelease(PressRelease pressRelease) {
        return pressReleaseRepository.save(pressRelease);
    }

    @Override
    public void deletePressRelease(Long id) {
        pressReleaseRepository.deleteById(id);
    }

    @Override
    public List<PressRelease> getVisiblePressReleases() {
        return pressReleaseRepository.findByVisibleTrue();
    }
}
