package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QAnnounce is a Querydsl query type for Announce
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAnnounce extends EntityPathBase<Announce> {

    private static final long serialVersionUID = 2122712296L;

    public static final QAnnounce announce = new QAnnounce("announce");

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QAnnounce(String variable) {
        super(Announce.class, forVariable(variable));
    }

    public QAnnounce(Path<? extends Announce> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAnnounce(PathMetadata metadata) {
        super(Announce.class, metadata);
    }

}

