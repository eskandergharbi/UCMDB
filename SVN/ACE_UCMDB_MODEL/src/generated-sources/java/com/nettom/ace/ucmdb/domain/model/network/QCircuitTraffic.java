package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuitTraffic is a Querydsl query type for CircuitTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCircuitTraffic extends EntityPathBase<CircuitTraffic> {

    private static final long serialVersionUID = 1011348731L;

    public static final QCircuitTraffic circuitTraffic = new QCircuitTraffic("circuitTraffic");

    public final QCircuit _super = new QCircuit(this);

    //inherited
    public final NumberPath<Float> actualDemandsMbps = _super.actualDemandsMbps;

    public final StringPath addintionalInfo = createString("addintionalInfo");

    public final StringPath assignedElementId = createString("assignedElementId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> assignedElementType = createEnum("assignedElementType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath backToBack = _super.backToBack;

    //inherited
    public final NumberPath<Integer> bwRequirement = _super.bwRequirement;

    //inherited
    public final NumberPath<Float> capacity = _super.capacity;

    public final DateTimePath<java.time.LocalDateTime> circuitDate = createDateTime("circuitDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath circuitType = _super.circuitType;

    public final StringPath collectionSiteParam = createString("collectionSiteParam");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes> demandTrafficType = _super.demandTrafficType;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath destination = _super.destination;

    //inherited
    public final StringPath endNodeIP = _super.endNodeIP;

    //inherited
    public final StringPath groupName = _super.groupName;

    //inherited
    public final StringPath id = _super.id;

    public final StringPath inInterface = createString("inInterface");

    public final StringPath inTribDetail = createString("inTribDetail");

    public final BooleanPath isMain = createBoolean("isMain");

    public final StringPath mplsVpnId = createString("mplsVpnId");

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = _super.nodeType;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath operator = _super.operator;

    public final StringPath outInterface = createString("outInterface");

    public final StringPath outTribDetail = createString("outTribDetail");

    //inherited
    public final StringPath protectedId = _super.protectedId;

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    //inherited
    public final StringPath route = _super.route;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBPieceType> serviceType = _super.serviceType;

    //inherited
    public final StringPath startNodeIP = _super.startNodeIP;

    public final BooleanPath tdm = createBoolean("tdm");

    public final StringPath terminationSiteParam = createString("terminationSiteParam");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = _super.transmissionMode;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final StringPath vlan = _super.vlan;

    public QCircuitTraffic(String variable) {
        super(CircuitTraffic.class, forVariable(variable));
    }

    public QCircuitTraffic(Path<? extends CircuitTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuitTraffic(PathMetadata metadata) {
        super(CircuitTraffic.class, metadata);
    }

}

