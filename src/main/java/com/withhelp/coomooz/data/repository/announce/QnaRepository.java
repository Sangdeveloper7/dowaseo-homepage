package com.withhelp.coomooz.data.repository.announce;


import com.withhelp.coomooz.data.dto.announce.QnaDto;
import com.withhelp.coomooz.data.entity.announcepage.Qna;
import org.springframework.stereotype.Repository;

@Repository("QnaRepository")
public interface QnaRepository {
    Qna findByUid(Long uid);
    Qna deleteByUid(Long uid);
    Qna readByUid (Long uid);
}
