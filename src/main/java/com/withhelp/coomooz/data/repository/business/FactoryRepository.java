package com.withhelp.coomooz.data.repository.business;


import com.withhelp.coomooz.data.entity.businesspage.Factory;
import org.springframework.stereotype.Repository;

@Repository("FactoryRepository")
public interface FactoryRepository {
    Factory findByUid(Long uid);
    Factory deleteByUid(Long uid);
    Factory readByUid (Long uid);
}
