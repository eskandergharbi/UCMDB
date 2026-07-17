package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMultiTechnologyAccess is a Querydsl query type for MultiTechnologyAccess
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMultiTechnologyAccess extends EntityPathBase<MultiTechnologyAccess> {

    private static final long serialVersionUID = 168028130L;

    public static final QMultiTechnologyAccess multiTechnologyAccess = new QMultiTechnologyAccess("multiTechnologyAccess");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMultiTechnologyAccess(String variable) {
        super(MultiTechnologyAccess.class, forVariable(variable));
    }

    public QMultiTechnologyAccess(Path<? extends MultiTechnologyAccess> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMultiTechnologyAccess(PathMetadata metadata) {
        super(MultiTechnologyAccess.class, metadata);
    }

}

