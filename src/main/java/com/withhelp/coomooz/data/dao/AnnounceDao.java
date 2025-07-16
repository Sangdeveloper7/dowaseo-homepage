package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Announce;

import java.util.List;
import java.util.Optional;

public interface AnnounceDao {
    Optional<Announce> getAnnounce(Long id);
    List<Announce> getAllAnnounces();
    Announce saveAnnounce(Announce announce);
    void deleteAnnounce(Long id);
    Optional<Announce> getLatestAnnounce();
}
