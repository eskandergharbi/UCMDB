package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvENodeB is a Querydsl query type for InvENodeB
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvENodeB extends EntityPathBase<InvENodeB> {

    private static final long serialVersionUID = 865628445L;

    public static final QInvENodeB invENodeB = new QInvENodeB("invENodeB");

    public final NumberPath<Long> beRequirementSrate = createNumber("beRequirementSrate", Long.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final NumberPath<Float> downlinkPeakThroughput = createNumber("downlinkPeakThroughput", Float.class);

    public final StringPath dtype = createString("dtype");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Long> ethVcMapping = createNumber("ethVcMapping", Long.class);

    public final StringPath externalCode = createString("externalCode");

    public final BooleanPath icicSupported = createBoolean("icicSupported");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> interactiveRequirementSrate = createNumber("interactiveRequirementSrate", Long.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxNbOfCells = createNumber("maxNbOfCells", Long.class);

    public final NumberPath<Long> maxNbOutgoingsPorts = createNumber("maxNbOutgoingsPorts", Long.class);

    public final NumberPath<Long> maxNbUsersSupported = createNumber("maxNbUsersSupported", Long.class);

    public final NumberPath<Float> maxPowerInDownlink = createNumber("maxPowerInDownlink", Float.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorName = createString("operatorName");

    public final NumberPath<Long> priorityRequirementSrate = createNumber("priorityRequirementSrate", Long.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath roleContainer = createString("roleContainer");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath tddSupported = createBoolean("tddSupported");

    public final NumberPath<Long> transmissionArchitectureMode = createNumber("transmissionArchitectureMode", Long.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeModel = createString("typeModel");

    public final StringPath typeName = createString("typeName");

    public final BooleanPath uplink64QAMSupported = createBoolean("uplink64QAMSupported");

    public final NumberPath<Float> uplinkPeakThroughput = createNumber("uplinkPeakThroughput", Float.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public QInvENodeB(String variable) {
        super(InvENodeB.class, forVariable(variable));
    }

    public QInvENodeB(Path<? extends InvENodeB> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvENodeB(PathMetadata metadata) {
        super(InvENodeB.class, metadata);
    }

}

