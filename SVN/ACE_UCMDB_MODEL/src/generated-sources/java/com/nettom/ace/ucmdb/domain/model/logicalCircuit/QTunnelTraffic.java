package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTunnelTraffic is a Querydsl query type for TunnelTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTunnelTraffic extends EntityPathBase<TunnelTraffic> {

    private static final long serialVersionUID = -1173008242L;

    public static final QTunnelTraffic tunnelTraffic = new QTunnelTraffic("tunnelTraffic");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tunnelId = createString("tunnelId");

    public final StringPath versionId = createString("versionId");

    public QTunnelTraffic(String variable) {
        super(TunnelTraffic.class, forVariable(variable));
    }

    public QTunnelTraffic(Path<? extends TunnelTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTunnelTraffic(PathMetadata metadata) {
        super(TunnelTraffic.class, metadata);
    }

}

