package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBusinessIntroduce is a Querydsl query type for BusinessIntroduce
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBusinessIntroduce extends EntityPathBase<BusinessIntroduce> {

    private static final long serialVersionUID = 2100383648L;

    public static final QBusinessIntroduce businessIntroduce = new QBusinessIntroduce("businessIntroduce");

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QBusinessIntroduce(String variable) {
        super(BusinessIntroduce.class, forVariable(variable));
    }

    public QBusinessIntroduce(Path<? extends BusinessIntroduce> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBusinessIntroduce(PathMetadata metadata) {
        super(BusinessIntroduce.class, metadata);
    }

}

