package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoreElement is a Querydsl query type for CoreElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoreElement extends EntityPathBase<CoreElement> {

    private static final long serialVersionUID = -1947603818L;

    public static final QCoreElement coreElement = new QCoreElement("coreElement");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final StringPath preCfg = createString("preCfg");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QCoreElement(String variable) {
        super(CoreElement.class, forVariable(variable));
    }

    public QCoreElement(Path<? extends CoreElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoreElement(PathMetadata metadata) {
        super(CoreElement.class, metadata);
    }

}

