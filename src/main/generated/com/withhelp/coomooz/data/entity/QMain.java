package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QMain is a Querydsl query type for Main
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMain extends EntityPathBase<Main> {

    private static final long serialVersionUID = 285445560L;

    public static final QMain main = new QMain("main");

    public final NumberPath<Long> backgroundImageId = createNumber("backgroundImageId", Long.class);

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QMain(String variable) {
        super(Main.class, forVariable(variable));
    }

    public QMain(Path<? extends Main> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMain(PathMetadata metadata) {
        super(Main.class, metadata);
    }

}

