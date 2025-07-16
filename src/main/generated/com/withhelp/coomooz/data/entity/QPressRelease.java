package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QPressRelease is a Querydsl query type for PressRelease
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPressRelease extends EntityPathBase<PressRelease> {

    private static final long serialVersionUID = -47418557L;

    public static final QPressRelease pressRelease = new QPressRelease("pressRelease");

    public final StringPath companyName = createString("companyName");

    public final StringPath content = createString("content");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath link = createString("link");

    public final DateTimePath<java.time.LocalDateTime> releaseDate = createDateTime("releaseDate", java.time.LocalDateTime.class);

    public final StringPath title = createString("title");

    public final NumberPath<Integer> viewCount = createNumber("viewCount", Integer.class);

    public final BooleanPath visible = createBoolean("visible");

    public QPressRelease(String variable) {
        super(PressRelease.class, forVariable(variable));
    }

    public QPressRelease(Path<? extends PressRelease> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPressRelease(PathMetadata metadata) {
        super(PressRelease.class, metadata);
    }

}

