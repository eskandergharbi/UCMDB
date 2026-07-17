package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDxx is a Querydsl query type for Dxx
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDxx extends EntityPathBase<Dxx> {

    private static final long serialVersionUID = 575107760L;

    public static final QDxx dxx = new QDxx("dxx");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QDxx(String variable) {
        super(Dxx.class, forVariable(variable));
    }

    public QDxx(Path<? extends Dxx> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDxx(PathMetadata metadata) {
        super(Dxx.class, metadata);
    }

}

