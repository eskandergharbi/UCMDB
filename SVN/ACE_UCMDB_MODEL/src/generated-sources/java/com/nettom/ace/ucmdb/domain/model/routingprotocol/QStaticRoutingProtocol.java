package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QStaticRoutingProtocol is a Querydsl query type for StaticRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QStaticRoutingProtocol extends EntityPathBase<StaticRoutingProtocol> {

    private static final long serialVersionUID = 2019156569L;

    public static final QStaticRoutingProtocol staticRoutingProtocol = new QStaticRoutingProtocol("staticRoutingProtocol");

    public final QRoutingProtocol _super = new QRoutingProtocol(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    public final StringPath destIpAddress = createString("destIpAddress");

    public final StringPath destName = createString("destName");

    public final StringPath destSubnetMask = createString("destSubnetMask");

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath globalStaticRoutingProtocolId = createString("globalStaticRoutingProtocolId");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfaceName = createString("interfaceName");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nextHopIpAddress = createString("nextHopIpAddress");

    public final StringPath nextHopName = createString("nextHopName");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final NumberPath<Integer> order = createNumber("order", Integer.class);

    public final NumberPath<Integer> preference = createNumber("preference", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Long> tag = createNumber("tag", Long.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vrfName = createString("vrfName");

    public QStaticRoutingProtocol(String variable) {
        super(StaticRoutingProtocol.class, forVariable(variable));
    }

    public QStaticRoutingProtocol(Path<? extends StaticRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QStaticRoutingProtocol(PathMetadata metadata) {
        super(StaticRoutingProtocol.class, metadata);
    }

}

