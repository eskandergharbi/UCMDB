package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGlobalStaticRoutingProtocol is a Querydsl query type for GlobalStaticRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGlobalStaticRoutingProtocol extends EntityPathBase<GlobalStaticRoutingProtocol> {

    private static final long serialVersionUID = 69967798L;

    public static final QGlobalStaticRoutingProtocol globalStaticRoutingProtocol = new QGlobalStaticRoutingProtocol("globalStaticRoutingProtocol");

    public final QRoutingProtocol _super = new QRoutingProtocol(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath commandLine = createString("commandLine");

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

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

    public final StringPath versionId = createString("versionId");

    public QGlobalStaticRoutingProtocol(String variable) {
        super(GlobalStaticRoutingProtocol.class, forVariable(variable));
    }

    public QGlobalStaticRoutingProtocol(Path<? extends GlobalStaticRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGlobalStaticRoutingProtocol(PathMetadata metadata) {
        super(GlobalStaticRoutingProtocol.class, metadata);
    }

}

