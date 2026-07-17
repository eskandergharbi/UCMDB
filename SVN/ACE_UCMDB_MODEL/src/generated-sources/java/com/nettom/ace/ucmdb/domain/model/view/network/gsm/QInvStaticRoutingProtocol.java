package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvStaticRoutingProtocol is a Querydsl query type for InvStaticRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvStaticRoutingProtocol extends EntityPathBase<InvStaticRoutingProtocol> {

    private static final long serialVersionUID = 1008701678L;

    public static final QInvStaticRoutingProtocol invStaticRoutingProtocol = new QInvStaticRoutingProtocol("invStaticRoutingProtocol");

    public final com.nettom.ace.ucmdb.domain.model.routingprotocol.QRoutingProtocol _super = new com.nettom.ace.ucmdb.domain.model.routingprotocol.QRoutingProtocol(this);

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

    public QInvStaticRoutingProtocol(String variable) {
        super(InvStaticRoutingProtocol.class, forVariable(variable));
    }

    public QInvStaticRoutingProtocol(Path<? extends InvStaticRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvStaticRoutingProtocol(PathMetadata metadata) {
        super(InvStaticRoutingProtocol.class, metadata);
    }

}

