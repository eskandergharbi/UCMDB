package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVrfRoutingTable is a Querydsl query type for InvVrfRoutingTable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVrfRoutingTable extends EntityPathBase<InvVrfRoutingTable> {

    private static final long serialVersionUID = -239194320L;

    public static final QInvVrfRoutingTable invVrfRoutingTable = new QInvVrfRoutingTable("invVrfRoutingTable");

    public final NumberPath<Double> adminCost = createNumber("adminCost", Double.class);

    public final StringPath age = createString("age");

    public final BooleanPath defaultGateway = createBoolean("defaultGateway");

    public final StringPath description = createString("description");

    public final StringPath destIp = createString("destIp");

    public final StringPath destMask = createString("destMask");

    public final StringPath id = createString("id");

    public final NumberPath<Double> metric = createNumber("metric", Double.class);

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType> routingProtocolType = createEnum("routingProtocolType", com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType.class);

    public final StringPath srcInterface = createString("srcInterface");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vpnId = createString("vpnId");

    public final StringPath vpnName = createString("vpnName");

    public QInvVrfRoutingTable(String variable) {
        super(InvVrfRoutingTable.class, forVariable(variable));
    }

    public QInvVrfRoutingTable(Path<? extends InvVrfRoutingTable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVrfRoutingTable(PathMetadata metadata) {
        super(InvVrfRoutingTable.class, metadata);
    }

}

