package com.withhelp.coomooz.data.repository.announce;

import ch.qos.logback.classic.Logger;
import com.querydsl.jpa.impl.JPAUpdateClause;
import com.withhelp.coomooz.controller.AnnounceController;
import com.withhelp.coomooz.data.dto.announce.QnaDto;
import com.withhelp.coomooz.data.entity.announcepage.Announcement;
import com.withhelp.coomooz.data.entity.announcepage.QAnnouncement;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.support.QuerydslRepositorySupport;

public class QnaRepositoryCustomImpl extends QuerydslRepositorySupport implements QnaRepositoryCustom {

    public QnaRepositoryCustomImpl(){
        super(QnaRepositoryCustomImpl.class);
    }

    private final Logger LOGGER = (Logger) LoggerFactory.getLogger(AnnounceController.class);


    @Override
    public QnaDto updateByDto(QnaDto qnaDto) {
        QAnnouncement qAnnouncement = QAnnouncement.announcement;
        JPAUpdateClause updateClause = new JPAUpdateClause(getEntityManager(), qAnnouncement);

        updateClause.where(qAnnouncement.uid.eq(qnaDto.getUid()))
                .set(qAnnouncement.announcement_title, qnaDto.getQna_title())
                .set(qAnnouncement.announcement_content, qnaDto.getQna_date())
                .execute();

        return qnaDto;
    }
}
