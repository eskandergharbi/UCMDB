package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHss is a Querydsl query type for Hss
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHss extends EntityPathBase<Hss> {

    private static final long serialVersionUID = -57097215L;

    public static final QHss hss = new QHss("hss");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> maxNbSubscribers = createNumber("maxNbSubscribers", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QHss(String variable) {
        super(Hss.class, forVariable(variable));
    }

    public QHss(Path<? extends Hss> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHss(PathMetadata metadata) {
        super(Hss.class, metadata);
    }

}

