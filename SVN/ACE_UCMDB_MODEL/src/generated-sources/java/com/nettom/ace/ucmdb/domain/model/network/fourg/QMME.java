package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMME is a Querydsl query type for MME
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMME extends EntityPathBase<MME> {

    private static final long serialVersionUID = -1754086447L;

    public static final QMME mME = new QMME("mME");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMME(String variable) {
        super(MME.class, forVariable(variable));
    }

    public QMME(Path<? extends MME> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMME(PathMetadata metadata) {
        super(MME.class, metadata);
    }

}

