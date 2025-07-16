package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.MainDao;
import com.withhelp.coomooz.data.entity.Main;
import com.withhelp.coomooz.data.repository.MainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MainDaoImpl implements MainDao {

    private final MainRepository mainRepository;

    @Autowired
    public MainDaoImpl(MainRepository mainRepository) {
        this.mainRepository = mainRepository;
    }

    @Override
    public Main createMain(Main main) {
        return mainRepository.save(main);
    }

    @Override
    public Optional<Main> getMain(Long id) {
        return mainRepository.findById(id);
    }

    @Override
    public List<Main> getAllMains() {
        return mainRepository.findAll();
    }

    @Override
    public Main updateMain(Main main) {
        return mainRepository.save(main);
    }

    @Override
    public void deleteMain(Long id) {
        mainRepository.deleteById(id);
    }

    @Override
    public Optional<Main> getLatestMainContent() {
        return mainRepository.findLatestMainContent();
    }
}