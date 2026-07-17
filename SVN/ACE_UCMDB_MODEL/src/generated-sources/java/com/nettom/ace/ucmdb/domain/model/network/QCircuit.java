package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuit is a Querydsl query type for Circuit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCircuit extends EntityPathBase<Circuit> {

    private static final long serialVersionUID = -1590302046L;

    public static final QCircuit circuit = new QCircuit("circuit");

    public final NumberPath<Float> actualDemandsMbps = createNumber("actualDemandsMbps", Float.class);

    public final StringPath backToBack = createString("backToBack");

    public final NumberPath<Integer> bwRequirement = createNumber("bwRequirement", Integer.class);

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final StringPath circuitType = createString("circuitType");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes> demandTrafficType = createEnum("demandTrafficType", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes.class);

    public final StringPath destination = createString("destination");

    public final StringPath endNodeIP = createString("endNodeIP");

    public final StringPath groupName = createString("groupName");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final StringPath protectedId = createString("protectedId");

    public final StringPath route = createString("route");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBPieceType> serviceType = createEnum("serviceType", com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBPieceType.class);

    public final StringPath startNodeIP = createString("startNodeIP");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vlan = createString("vlan");

    public QCircuit(String variable) {
        super(Circuit.class, forVariable(variable));
    }

    public QCircuit(Path<? extends Circuit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuit(PathMetadata metadata) {
        super(Circuit.class, metadata);
    }

}

