package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole4G is a Querydsl query type for Role4G
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole4G extends EntityPathBase<Role4G> {

    private static final long serialVersionUID = 1053553917L;

    public static final QRole4G role4G = new QRole4G("role4G");

    public final QENodeB _super = new QENodeB(this);

    //inherited
    public final NumberPath<Long> af11BwPriority = _super.af11BwPriority;

    //inherited
    public final NumberPath<Long> af12BwPriority = _super.af12BwPriority;

    //inherited
    public final NumberPath<Long> beBwPriority = _super.beBwPriority;

    //inherited
    public final NumberPath<Float> downlinkPeakThroughput = _super.downlinkPeakThroughput;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = _super.ethVCMapping;

    //inherited
    public final BooleanPath icicSupported = _super.icicSupported;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Long> maxNbOfCells = _super.maxNbOfCells;

    //inherited
    public final NumberPath<Long> maxNbOfUsersSupp = _super.maxNbOfUsersSupp;

    //inherited
    public final NumberPath<Long> maxNbOutgoingsPorts = _super.maxNbOutgoingsPorts;

    //inherited
    public final NumberPath<Float> maxPowerInDownlink = _super.maxPowerInDownlink;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath operator = _super.operator;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    public final StringPath roleContainer = createString("roleContainer");

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final BooleanPath tddSupported = _super.tddSupported;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = _super.transmissionArchitectureMode;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final BooleanPath uplink64QAMSupported = _super.uplink64QAMSupported;

    //inherited
    public final NumberPath<Float> uplinkPeakThroughput = _super.uplinkPeakThroughput;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public QRole4G(String variable) {
        super(Role4G.class, forVariable(variable));
    }

    public QRole4G(Path<? extends Role4G> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole4G(PathMetadata metadata) {
        super(Role4G.class, metadata);
    }

}

