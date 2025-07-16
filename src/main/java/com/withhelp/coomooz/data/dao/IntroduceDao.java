package com.withhelp.coomooz.data.dao;

import com.withhelp.coomooz.data.entity.Introduce;

import java.util.List;
import java.util.Optional;

public interface IntroduceDao {
    Optional<Introduce> getIntroduce(Long id);
    List<Introduce> getAllIntroduces();
    Introduce saveIntroduce(Introduce introduce);
    void deleteIntroduce(Long id);
    Optional<Introduce> getLatestIntroduce();
}
