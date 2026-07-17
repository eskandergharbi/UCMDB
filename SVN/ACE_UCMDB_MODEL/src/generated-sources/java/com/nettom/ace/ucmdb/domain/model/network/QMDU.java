package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMDU is a Querydsl query type for MDU
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMDU extends EntityPathBase<MDU> {

    private static final long serialVersionUID = -57093897L;

    public static final QMDU mDU = new QMDU("mDU");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMDU(String variable) {
        super(MDU.class, forVariable(variable));
    }

    public QMDU(Path<? extends MDU> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMDU(PathMetadata metadata) {
        super(MDU.class, metadata);
    }

}

