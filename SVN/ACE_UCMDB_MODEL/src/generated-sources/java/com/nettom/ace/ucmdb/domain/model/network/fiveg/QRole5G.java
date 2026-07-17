package com.nettom.ace.ucmdb.domain.model.network.fiveg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole5G is a Querydsl query type for Role5G
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole5G extends EntityPathBase<Role5G> {

    private static final long serialVersionUID = 775918248L;

    public static final QRole5G role5G = new QRole5G("role5G");

    public final QGNodeB _super = new QGNodeB(this);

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

    public QRole5G(String variable) {
        super(Role5G.class, forVariable(variable));
    }

    public QRole5G(Path<? extends Role5G> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole5G(PathMetadata metadata) {
        super(Role5G.class, metadata);
    }

}

