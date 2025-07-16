package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.IntroduceDao;
import com.withhelp.coomooz.data.entity.Introduce;
import com.withhelp.coomooz.data.repository.IntroduceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class IntroduceDaoImpl implements IntroduceDao {

    private final IntroduceRepository introduceRepository;

    @Override
    public Optional<Introduce> getIntroduce(Long id) {
        return introduceRepository.findById(id);
    }

    @Override
    public List<Introduce> getAllIntroduces() {
        return introduceRepository.findAll();
    }

    @Override
    public Introduce saveIntroduce(Introduce introduce) {
        return introduceRepository.save(introduce);
    }

    @Override
    public void deleteIntroduce(Long id) {
        introduceRepository.deleteById(id);
    }

    @Override
    public Optional<Introduce> getLatestIntroduce() {
        return introduceRepository.findTopByOrderByCreatedAtDesc();
    }
}
