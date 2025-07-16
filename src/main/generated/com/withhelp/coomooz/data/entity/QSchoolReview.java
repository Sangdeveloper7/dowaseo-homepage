package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QSchoolReview is a Querydsl query type for SchoolReview
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSchoolReview extends EntityPathBase<SchoolReview> {

    private static final long serialVersionUID = -2051280661L;

    public static final QSchoolReview schoolReview = new QSchoolReview("schoolReview");

    public final NumberPath<Double> completionRate = createNumber("completionRate", Double.class);

    public final StringPath content = createString("content");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath name = createString("name");

    public final NumberPath<Double> readingIncreaseRate = createNumber("readingIncreaseRate", Double.class);

    public final StringPath representativeName = createString("representativeName");

    public final StringPath representativeReview = createString("representativeReview");

    public final NumberPath<Integer> studentCount = createNumber("studentCount", Integer.class);

    public final NumberPath<Integer> targetCount = createNumber("targetCount", Integer.class);

    public final BooleanPath visible = createBoolean("visible");

    public QSchoolReview(String variable) {
        super(SchoolReview.class, forVariable(variable));
    }

    public QSchoolReview(Path<? extends SchoolReview> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSchoolReview(PathMetadata metadata) {
        super(SchoolReview.class, metadata);
    }

}

