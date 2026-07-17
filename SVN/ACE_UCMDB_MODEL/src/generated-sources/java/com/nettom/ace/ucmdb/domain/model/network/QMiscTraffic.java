package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMiscTraffic is a Querydsl query type for MiscTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMiscTraffic extends EntityPathBase<MiscTraffic> {

    private static final long serialVersionUID = -1960748630L;

    public static final QMiscTraffic miscTraffic = new QMiscTraffic("miscTraffic");

    public final StringPath boardType = createString("boardType");

    public final StringPath id = createString("id");

    public final BooleanPath locked = createBoolean("locked");

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public QMiscTraffic(String variable) {
        super(MiscTraffic.class, forVariable(variable));
    }

    public QMiscTraffic(Path<? extends MiscTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMiscTraffic(PathMetadata metadata) {
        super(MiscTraffic.class, metadata);
    }

}

