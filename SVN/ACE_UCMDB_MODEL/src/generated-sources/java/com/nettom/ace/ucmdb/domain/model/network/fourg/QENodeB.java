package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QENodeB is a Querydsl query type for ENodeB
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QENodeB extends EntityPathBase<ENodeB> {

    private static final long serialVersionUID = 650988687L;

    public static final QENodeB eNodeB = new QENodeB("eNodeB");

    public final NumberPath<Long> af11BwPriority = createNumber("af11BwPriority", Long.class);

    public final NumberPath<Long> af12BwPriority = createNumber("af12BwPriority", Long.class);

    public final NumberPath<Long> beBwPriority = createNumber("beBwPriority", Long.class);

    public final NumberPath<Float> downlinkPeakThroughput = createNumber("downlinkPeakThroughput", Float.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final BooleanPath icicSupported = createBoolean("icicSupported");

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxNbOfCells = createNumber("maxNbOfCells", Long.class);

    public final NumberPath<Long> maxNbOfUsersSupp = createNumber("maxNbOfUsersSupp", Long.class);

    public final NumberPath<Long> maxNbOutgoingsPorts = createNumber("maxNbOutgoingsPorts", Long.class);

    public final NumberPath<Float> maxPowerInDownlink = createNumber("maxPowerInDownlink", Float.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final BooleanPath tddSupported = createBoolean("tddSupported");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = createEnum("transmissionArchitectureMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture.class);

    public final StringPath type = createString("type");

    public final BooleanPath uplink64QAMSupported = createBoolean("uplink64QAMSupported");

    public final NumberPath<Float> uplinkPeakThroughput = createNumber("uplinkPeakThroughput", Float.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> vlanId = createNumber("vlanId", Long.class);

    public QENodeB(String variable) {
        super(ENodeB.class, forVariable(variable));
    }

    public QENodeB(Path<? extends ENodeB> path) {
        super(path.getType(), path.getMetadata());
    }

    public QENodeB(PathMetadata metadata) {
        super(ENodeB.class, metadata);
    }

}

