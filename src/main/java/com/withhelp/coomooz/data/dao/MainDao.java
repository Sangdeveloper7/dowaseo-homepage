package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Main;

import java.util.List;
import java.util.Optional;

public interface MainDao {
    Main createMain(Main main);
    Optional<Main> getMain(Long id);
    List<Main> getAllMains();
    Main updateMain(Main main);
    void deleteMain(Long id);
    Optional<Main> getLatestMainContent();
}