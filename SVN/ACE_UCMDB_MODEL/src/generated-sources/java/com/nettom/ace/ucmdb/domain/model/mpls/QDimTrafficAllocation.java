package com.nettom.ace.ucmdb.domain.model.mpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDimTrafficAllocation is a Querydsl query type for DimTrafficAllocation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDimTrafficAllocation extends EntityPathBase<DimTrafficAllocation> {

    private static final long serialVersionUID = -1654818926L;

    public static final QDimTrafficAllocation dimTrafficAllocation = new QDimTrafficAllocation("dimTrafficAllocation");

    public final NumberPath<Float> classifiedTraffic = createNumber("classifiedTraffic", Float.class);

    public final StringPath groupId = createString("groupId");

    public final StringPath id = createString("id");

    public final StringPath l1LinkId = createString("l1LinkId");

    public final StringPath multiplexedId = createString("multiplexedId");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Float> traffic = createNumber("traffic", Float.class);

    public final StringPath trafficNodeId = createString("trafficNodeId");

    public final EnumPath<MplsTypes.UserDemandsTrafficTypes> trafficType = createEnum("trafficType", MplsTypes.UserDemandsTrafficTypes.class);

    public final StringPath trLinkId = createString("trLinkId");

    public final StringPath versionId = createString("versionId");

    public QDimTrafficAllocation(String variable) {
        super(DimTrafficAllocation.class, forVariable(variable));
    }

    public QDimTrafficAllocation(Path<? extends DimTrafficAllocation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDimTrafficAllocation(PathMetadata metadata) {
        super(DimTrafficAllocation.class, metadata);
    }

}

