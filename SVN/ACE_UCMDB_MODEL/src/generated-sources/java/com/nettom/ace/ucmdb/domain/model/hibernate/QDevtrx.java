package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDevtrx is a Querydsl query type for Devtrx
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDevtrx extends EntityPathBase<Devtrx> {

    private static final long serialVersionUID = 210468680L;

    public static final QDevtrx devtrx = new QDevtrx("devtrx");

    public final StringPath bsMw = createString("bsMw");

    public final StringPath channel = createString("channel");

    public final NumberPath<java.math.BigDecimal> chsequence = createNumber("chsequence", java.math.BigDecimal.class);

    public final EnumPath<Devtrx.ChType> chtype = createEnum("chtype", Devtrx.ChType.class);

    public final StringPath polarisation = createString("polarisation");

    public final StringPath trxidx = createString("trxidx");

    public QDevtrx(String variable) {
        super(Devtrx.class, forVariable(variable));
    }

    public QDevtrx(Path<? extends Devtrx> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDevtrx(PathMetadata metadata) {
        super(Devtrx.class, metadata);
    }

}

