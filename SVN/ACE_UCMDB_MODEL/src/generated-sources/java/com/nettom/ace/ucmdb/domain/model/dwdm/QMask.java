package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMask is a Querydsl query type for Mask
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMask extends EntityPathBase<Mask> {

    private static final long serialVersionUID = -454333769L;

    public static final QMask mask = new QMask("mask");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMask(String variable) {
        super(Mask.class, forVariable(variable));
    }

    public QMask(Path<? extends Mask> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMask(PathMetadata metadata) {
        super(Mask.class, metadata);
    }

}

