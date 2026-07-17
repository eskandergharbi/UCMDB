package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpVrfRecord is a Querydsl query type for IpVrfRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpVrfRecord extends EntityPathBase<IpVrfRecord> {

    private static final long serialVersionUID = -401871587L;

    public static final QIpVrfRecord ipVrfRecord = new QIpVrfRecord("ipVrfRecord");

    public final QIPRoutingTableRecord _super = new QIPRoutingTableRecord(this);

    //inherited
    public final NumberPath<Double> adminCost = _super.adminCost;

    //inherited
    public final StringPath age = _super.age;

    //inherited
    public final BooleanPath defaultGateway = _super.defaultGateway;

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final StringPath destinationIP = _super.destinationIP;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath mask = _super.mask;

    //inherited
    public final NumberPath<Double> metric = _super.metric;

    //inherited
    public final StringPath nextHopIP = _super.nextHopIP;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = _super.nodeType;

    //inherited
    public final NumberPath<Integer> recordOrder = _super.recordOrder;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType> routingProtocolType = _super.routingProtocolType;

    //inherited
    public final StringPath srcInterface = _super.srcInterface;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = _super.status;

    //inherited
    public final StringPath versionid = _super.versionid;

    public final StringPath vpnId = createString("vpnId");

    public QIpVrfRecord(String variable) {
        super(IpVrfRecord.class, forVariable(variable));
    }

    public QIpVrfRecord(Path<? extends IpVrfRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpVrfRecord(PathMetadata metadata) {
        super(IpVrfRecord.class, metadata);
    }

}

