package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QELineLogicalCircuit is a Querydsl query type for ELineLogicalCircuit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QELineLogicalCircuit extends EntityPathBase<ELineLogicalCircuit> {

    private static final long serialVersionUID = 365663058L;

    public static final QELineLogicalCircuit eLineLogicalCircuit = new QELineLogicalCircuit("eLineLogicalCircuit");

    public final QLogicalCircuit _super = new QLogicalCircuit(this);

    //inherited
    public final StringPath affinity = _super.affinity;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customerId = createString("customerId");

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final BooleanPath direction = _super.direction;

    //inherited
    public final StringPath endNodeId = _super.endNodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> endNodeType = _super.endNodeType;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath identifier = _super.identifier;

    public final StringPath inCVlan = createString("inCVlan");

    public final StringPath inInterface = createString("inInterface");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath inSVlan = createString("inSVlan");

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath outCVlan = createString("outCVlan");

    public final StringPath outInterface = createString("outInterface");

    public final StringPath outSVlan = createString("outSVlan");

    //inherited
    public final StringPath protectedCircuitId = _super.protectedCircuitId;

    public final StringPath serviceTypeId = createString("serviceTypeId");

    public final StringPath siteComment = createString("siteComment");

    //inherited
    public final StringPath startNodeId = _super.startNodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> startNodeType = _super.startNodeType;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final NumberPath<Float> trafficLoad = _super.trafficLoad;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType> trafficType = _super.trafficType;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType> tunneltype = _super.tunneltype;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Integer> vlanId = _super.vlanId;

    public QELineLogicalCircuit(String variable) {
        super(ELineLogicalCircuit.class, forVariable(variable));
    }

    public QELineLogicalCircuit(Path<? extends ELineLogicalCircuit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QELineLogicalCircuit(PathMetadata metadata) {
        super(ELineLogicalCircuit.class, metadata);
    }

}

