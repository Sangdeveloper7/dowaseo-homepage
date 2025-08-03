package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QKakaoReview is a Querydsl query type for KakaoReview
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QKakaoReview extends EntityPathBase<KakaoReview> {

    private static final long serialVersionUID = 1057216796L;

    public static final QKakaoReview kakaoReview = new QKakaoReview("kakaoReview");

    public final StringPath childInfo = createString("childInfo");

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final StringPath customerName = createString("customerName");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath photoUrl = createString("photoUrl");

    public final NumberPath<Float> rating = createNumber("rating", Float.class);

    public final BooleanPath visible = createBoolean("visible");

    public QKakaoReview(String variable) {
        super(KakaoReview.class, forVariable(variable));
    }

    public QKakaoReview(Path<? extends KakaoReview> path) {
        super(path.getType(), path.getMetadata());
    }

    public QKakaoReview(PathMetadata metadata) {
        super(KakaoReview.class, metadata);
    }

}

