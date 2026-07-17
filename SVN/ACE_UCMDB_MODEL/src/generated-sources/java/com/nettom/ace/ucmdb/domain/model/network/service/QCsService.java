package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCsService is a Querydsl query type for CsService
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCsService extends EntityPathBase<CsService> {

    private static final long serialVersionUID = 623175589L;

    public static final QCsService csService = new QCsService("csService");

    public final BooleanPath availableWith3G = createBoolean("availableWith3G");

    public final BooleanPath availableWithGsm = createBoolean("availableWithGsm");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QCsService(String variable) {
        super(CsService.class, forVariable(variable));
    }

    public QCsService(Path<? extends CsService> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCsService(PathMetadata metadata) {
        super(CsService.class, metadata);
    }

}

