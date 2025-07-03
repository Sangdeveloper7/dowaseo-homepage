package com.withhelp.coomooz.data.repository.review;



import com.withhelp.coomooz.data.entity.reviewpage.Reviewer;
import org.springframework.stereotype.Repository;

@Repository("  ReviewerRepository")
public interface ReviewerRepository {
      Reviewer findByUid(Long uid);
      Reviewer deleteByUid(Long uid);
      Reviewer readByUid (Long uid);
}
