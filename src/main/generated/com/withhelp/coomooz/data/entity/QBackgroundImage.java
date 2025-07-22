package com.withhelp.coomooz.data.entity;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QBackgroundImage is a Querydsl query type for BackgroundImage
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBackgroundImage extends EntityPathBase<BackgroundImage> {

    private static final long serialVersionUID = -228310162L;

    public static final QBackgroundImage backgroundImage = new QBackgroundImage("backgroundImage");

    public final BooleanPath active = createBoolean("active");

    public final DateTimePath<java.time.LocalDateTime> createdAt = createDateTime("createdAt", java.time.LocalDateTime.class);

    public final StringPath filename = createString("filename");

    public final StringPath filePath = createString("filePath");

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public QBackgroundImage(String variable) {
        super(BackgroundImage.class, forVariable(variable));
    }

    public QBackgroundImage(Path<? extends BackgroundImage> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBackgroundImage(PathMetadata metadata) {
        super(BackgroundImage.class, metadata);
    }

}

