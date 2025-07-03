package com.withhelp.coomooz.data.repository.review;



import com.withhelp.coomooz.data.entity.introducepage.Organization;
import org.springframework.stereotype.Repository;

@Repository(" OrganizationRepository")
public interface OrganizationReviewRepository {
     Organization findByUid(Long uid);
     Organization deleteByUid(Long uid);
     Organization readByUid (Long uid);
}
