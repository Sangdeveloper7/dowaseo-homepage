package com.withhelp.coomooz.data.repository.introduce;



import com.withhelp.coomooz.data.entity.introducepage.CompanyHistory;
import org.springframework.stereotype.Repository;

@Repository("CompanyHistoryRepository")
public interface CompanyHistoryRepository {
    CompanyHistory findByUid(Long uid);
    CompanyHistory deleteByUid(Long uid);
    CompanyHistory readByUid (Long uid);
}
