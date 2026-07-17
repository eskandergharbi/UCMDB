package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvValidRoutingTable is a Querydsl query type for InvValidRoutingTable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvValidRoutingTable extends EntityPathBase<InvValidRoutingTable> {

    private static final long serialVersionUID = -695094398L;

    public static final QInvValidRoutingTable invValidRoutingTable = new QInvValidRoutingTable("invValidRoutingTable");

    public final NumberPath<Double> adminCost = createNumber("adminCost", Double.class);

    public final StringPath age = createString("age");

    public final BooleanPath defaultGateway = createBoolean("defaultGateway");

    public final StringPath description = createString("description");

    public final StringPath destIp = createString("destIp");

    public final StringPath destMask = createString("destMask");

    public final StringPath dType = createString("dType");

    public final StringPath id = createString("id");

    public final NumberPath<Double> metric = createNumber("metric", Double.class);

    public final StringPath name = createString("name");

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final NumberPath<Integer> recordOrder = createNumber("recordOrder", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType> routingProtocolType = createEnum("routingProtocolType", com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType.class);

    public final StringPath srcInterface = createString("srcInterface");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vpnId = createString("vpnId");

    public QInvValidRoutingTable(String variable) {
        super(InvValidRoutingTable.class, forVariable(variable));
    }

    public QInvValidRoutingTable(Path<? extends InvValidRoutingTable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvValidRoutingTable(PathMetadata metadata) {
        super(InvValidRoutingTable.class, metadata);
    }

}

