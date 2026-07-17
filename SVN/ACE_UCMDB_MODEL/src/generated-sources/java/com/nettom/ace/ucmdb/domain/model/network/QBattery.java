package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBattery is a Querydsl query type for Battery
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBattery extends EntityPathBase<Battery> {

    private static final long serialVersionUID = 1590466758L;

    public static final QBattery battery = new QBattery("battery");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> lastCheckUpdate = createDateTime("lastCheckUpdate", java.time.LocalDateTime.class);

    public final StringPath lastComment = createString("lastComment");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath site = createString("site");

    public final StringPath tag = createString("tag");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath warranty = createString("warranty");

    public QBattery(String variable) {
        super(Battery.class, forVariable(variable));
    }

    public QBattery(Path<? extends Battery> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBattery(PathMetadata metadata) {
        super(Battery.class, metadata);
    }

}

