package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSGW is a Querydsl query type for SGW
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSGW extends EntityPathBase<SGW> {

    private static final long serialVersionUID = -1754080849L;

    public static final QSGW sGW = new QSGW("sGW");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> maxNbThroughput = createNumber("maxNbThroughput", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QSGW(String variable) {
        super(SGW.class, forVariable(variable));
    }

    public QSGW(Path<? extends SGW> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSGW(PathMetadata metadata) {
        super(SGW.class, metadata);
    }

}

