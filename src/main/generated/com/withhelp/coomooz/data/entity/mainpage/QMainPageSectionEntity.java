package com.withhelp.coomooz.data.entity.mainpage;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.processing.Generated;
import com.querydsl.core.types.Path;


/**
 * QMainPageSectionEntity is a Querydsl query type for MainPageSectionEntity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMainPageSectionEntity extends EntityPathBase<MainPageSectionEntity> {

    private static final long serialVersionUID = -1293426311L;

    public static final QMainPageSectionEntity mainPageSectionEntity = new QMainPageSectionEntity("mainPageSectionEntity");

    public final com.withhelp.coomooz.data.entity.QBaseEntity _super = new com.withhelp.coomooz.data.entity.QBaseEntity(this);

    public final BooleanPath active = createBoolean("active");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> createdAt = _super.createdAt;

    public final NumberPath<Long> id = createNumber("id", Long.class);

    public final StringPath json_data = createString("json_data");

    public final StringPath section_type = createString("section_type");

    public final NumberPath<Integer> sort_order = createNumber("sort_order", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> updatedAt = _super.updatedAt;

    public QMainPageSectionEntity(String variable) {
        super(MainPageSectionEntity.class, forVariable(variable));
    }

    public QMainPageSectionEntity(Path<? extends MainPageSectionEntity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMainPageSectionEntity(PathMetadata metadata) {
        super(MainPageSectionEntity.class, metadata);
    }

}

