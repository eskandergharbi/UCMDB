package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLogicalCircuit is a Querydsl query type for LogicalCircuit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalCircuit extends EntityPathBase<LogicalCircuit> {

    private static final long serialVersionUID = -1847351641L;

    public static final QLogicalCircuit logicalCircuit = new QLogicalCircuit("logicalCircuit");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath affinity = createString("affinity");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    public final BooleanPath direction = createBoolean("direction");

    public final StringPath endNodeId = createString("endNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> endNodeType = createEnum("endNodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath protectedCircuitId = createString("protectedCircuitId");

    public final StringPath startNodeId = createString("startNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> startNodeType = createEnum("startNodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> trafficLoad = createNumber("trafficLoad", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType> trafficType = createEnum("trafficType", com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType> tunneltype = createEnum("tunneltype", com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Integer> vlanId = createNumber("vlanId", Integer.class);

    public QLogicalCircuit(String variable) {
        super(LogicalCircuit.class, forVariable(variable));
    }

    public QLogicalCircuit(Path<? extends LogicalCircuit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLogicalCircuit(PathMetadata metadata) {
        super(LogicalCircuit.class, metadata);
    }

}

