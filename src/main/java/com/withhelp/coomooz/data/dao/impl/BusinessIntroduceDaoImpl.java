package com.withhelp.coomooz.data.dao.impl;

import com.withhelp.coomooz.data.dao.BusinessIntroduceDao;
import com.withhelp.coomooz.data.entity.BusinessIntroduce;
import com.withhelp.coomooz.data.repository.BusinessIntroduceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BusinessIntroduceDaoImpl implements BusinessIntroduceDao {

    private final BusinessIntroduceRepository businessIntroduceRepository;

    @Override
    public Optional<BusinessIntroduce> getBusinessIntroduce(Long id) {
        return businessIntroduceRepository.findById(id);
    }

    @Override
    public List<BusinessIntroduce> getAllBusinessIntroduces() {
        return businessIntroduceRepository.findAll();
    }

    @Override
    public BusinessIntroduce saveBusinessIntroduce(BusinessIntroduce businessIntroduce) {
        return businessIntroduceRepository.save(businessIntroduce);
    }

    @Override
    public void deleteBusinessIntroduce(Long id) {
        businessIntroduceRepository.deleteById(id);
    }

    @Override
    public Optional<BusinessIntroduce> getLatestBusinessIntroduce() {
        return businessIntroduceRepository.findTopByOrderByCreatedAtDesc();
    }
}
