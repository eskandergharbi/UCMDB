package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCgp is a Querydsl query type for Cgp
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCgp extends EntityPathBase<Cgp> {

    private static final long serialVersionUID = -57102395L;

    public static final QCgp cgp = new QCgp("cgp");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QCgp(String variable) {
        super(Cgp.class, forVariable(variable));
    }

    public QCgp(Path<? extends Cgp> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCgp(PathMetadata metadata) {
        super(Cgp.class, metadata);
    }

}

