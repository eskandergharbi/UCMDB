package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QXDSLBox is a Querydsl query type for XDSLBox
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QXDSLBox extends EntityPathBase<XDSLBox> {

    private static final long serialVersionUID = -1221235681L;

    public static final QXDSLBox xDSLBox = new QXDSLBox("xDSLBox");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QXDSLBox(String variable) {
        super(XDSLBox.class, forVariable(variable));
    }

    public QXDSLBox(Path<? extends XDSLBox> path) {
        super(path.getType(), path.getMetadata());
    }

    public QXDSLBox(PathMetadata metadata) {
        super(XDSLBox.class, metadata);
    }

}

