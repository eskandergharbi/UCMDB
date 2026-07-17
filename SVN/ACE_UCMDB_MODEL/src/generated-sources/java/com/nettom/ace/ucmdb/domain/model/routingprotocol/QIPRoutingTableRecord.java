package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIPRoutingTableRecord is a Querydsl query type for IPRoutingTableRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIPRoutingTableRecord extends EntityPathBase<IPRoutingTableRecord> {

    private static final long serialVersionUID = 1259563063L;

    public static final QIPRoutingTableRecord iPRoutingTableRecord = new QIPRoutingTableRecord("iPRoutingTableRecord");

    public final QRoutingTableRecord _super = new QRoutingTableRecord(this);

    //inherited
    public final NumberPath<Double> adminCost = _super.adminCost;

    //inherited
    public final StringPath age = _super.age;

    public final BooleanPath defaultGateway = createBoolean("defaultGateway");

    //inherited
    public final StringPath description = _super.description;

    public final StringPath destinationIP = createString("destinationIP");

    //inherited
    public final StringPath id = _super.id;

    public final StringPath mask = createString("mask");

    //inherited
    public final NumberPath<Double> metric = _super.metric;

    public final StringPath nextHopIP = createString("nextHopIP");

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

    public QIPRoutingTableRecord(String variable) {
        super(IPRoutingTableRecord.class, forVariable(variable));
    }

    public QIPRoutingTableRecord(Path<? extends IPRoutingTableRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIPRoutingTableRecord(PathMetadata metadata) {
        super(IPRoutingTableRecord.class, metadata);
    }

}

