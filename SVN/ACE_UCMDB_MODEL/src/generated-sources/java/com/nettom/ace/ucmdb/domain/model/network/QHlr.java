package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHlr is a Querydsl query type for Hlr
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHlr extends EntityPathBase<Hlr> {

    private static final long serialVersionUID = -57097433L;

    public static final QHlr hlr = new QHlr("hlr");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> maxNbSubscribers = createNumber("maxNbSubscribers", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QHlr(String variable) {
        super(Hlr.class, forVariable(variable));
    }

    public QHlr(Path<? extends Hlr> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHlr(PathMetadata metadata) {
        super(Hlr.class, metadata);
    }

}

