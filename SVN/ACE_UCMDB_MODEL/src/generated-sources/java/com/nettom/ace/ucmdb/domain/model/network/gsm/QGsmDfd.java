package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmDfd is a Querydsl query type for GsmDfd
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmDfd extends EntityPathBase<GsmDfd> {

    private static final long serialVersionUID = 491745173L;

    public static final QGsmDfd gsmDfd = new QGsmDfd("gsmDfd");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public QGsmDfd(String variable) {
        super(GsmDfd.class, forVariable(variable));
    }

    public QGsmDfd(Path<? extends GsmDfd> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmDfd(PathMetadata metadata) {
        super(GsmDfd.class, metadata);
    }

}

