package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QONT is a Querydsl query type for ONT
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QONT extends EntityPathBase<ONT> {

    private static final long serialVersionUID = -57091666L;

    public static final QONT oNT = new QONT("oNT");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QONT(String variable) {
        super(ONT.class, forVariable(variable));
    }

    public QONT(Path<? extends ONT> path) {
        super(path.getType(), path.getMetadata());
    }

    public QONT(PathMetadata metadata) {
        super(ONT.class, metadata);
    }

}

