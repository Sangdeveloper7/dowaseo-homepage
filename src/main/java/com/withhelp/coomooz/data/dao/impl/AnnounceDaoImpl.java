package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.AnnounceDao;
import com.withhelp.coomooz.data.entity.Announce;
import com.withhelp.coomooz.data.repository.AnnounceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AnnounceDaoImpl implements AnnounceDao {

    private final AnnounceRepository announceRepository;

    @Override
    public Optional<Announce> getAnnounce(Long id) {
        return announceRepository.findById(id);
    }

    @Override
    public List<Announce> getAllAnnounces() {
        return announceRepository.findAll();
    }

    @Override
    public Announce saveAnnounce(Announce announce) {
        return announceRepository.save(announce);
    }

    @Override
    public void deleteAnnounce(Long id) {
        announceRepository.deleteById(id);
    }

    @Override
    public Optional<Announce> getLatestAnnounce() {
        return announceRepository.findTopByOrderByIdDesc();
    }
}
