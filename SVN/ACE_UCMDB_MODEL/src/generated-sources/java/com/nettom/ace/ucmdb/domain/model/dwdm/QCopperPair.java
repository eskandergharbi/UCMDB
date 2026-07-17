package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCopperPair is a Querydsl query type for CopperPair
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCopperPair extends EntityPathBase<CopperPair> {

    private static final long serialVersionUID = -2109123810L;

    public static final QCopperPair copperPair = new QCopperPair("copperPair");

    public final StringPath cableTube = createString("cableTube");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath info = createString("info");

    public final StringPath name = createString("name");

    public final StringPath operationalStatus = createString("operationalStatus");

    public final StringPath trLinkId = createString("trLinkId");

    public final StringPath versionId = createString("versionId");

    public QCopperPair(String variable) {
        super(CopperPair.class, forVariable(variable));
    }

    public QCopperPair(Path<? extends CopperPair> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCopperPair(PathMetadata metadata) {
        super(CopperPair.class, metadata);
    }

}

