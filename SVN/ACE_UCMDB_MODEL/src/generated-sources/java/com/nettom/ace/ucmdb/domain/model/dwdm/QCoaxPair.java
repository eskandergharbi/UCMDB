package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoaxPair is a Querydsl query type for CoaxPair
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoaxPair extends EntityPathBase<CoaxPair> {

    private static final long serialVersionUID = 254443880L;

    public static final QCoaxPair coaxPair = new QCoaxPair("coaxPair");

    public final StringPath cableTube = createString("cableTube");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath info = createString("info");

    public final StringPath name = createString("name");

    public final StringPath operationalStatus = createString("operationalStatus");

    public final StringPath trLinkId = createString("trLinkId");

    public final StringPath versionId = createString("versionId");

    public QCoaxPair(String variable) {
        super(CoaxPair.class, forVariable(variable));
    }

    public QCoaxPair(Path<? extends CoaxPair> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoaxPair(PathMetadata metadata) {
        super(CoaxPair.class, metadata);
    }

}

