package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QXDSLSplitter is a Querydsl query type for XDSLSplitter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QXDSLSplitter extends EntityPathBase<XDSLSplitter> {

    private static final long serialVersionUID = 244481267L;

    public static final QXDSLSplitter xDSLSplitter = new QXDSLSplitter("xDSLSplitter");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QXDSLSplitter(String variable) {
        super(XDSLSplitter.class, forVariable(variable));
    }

    public QXDSLSplitter(Path<? extends XDSLSplitter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QXDSLSplitter(PathMetadata metadata) {
        super(XDSLSplitter.class, metadata);
    }

}

