package com.nettom.ace.ucmdb.domain.model.view.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRouter is a Querydsl query type for InvRouter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRouter extends EntityPathBase<InvRouter> {

    private static final long serialVersionUID = 708845335L;

    public static final QInvRouter invRouter = new QInvRouter("invRouter");

    public final NumberPath<Long> af11BwPriority = createNumber("af11BwPriority", Long.class);

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12BwPriority = createNumber("af12BwPriority", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final NumberPath<Long> beBwPriority = createNumber("beBwPriority", Long.class);

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final BooleanPath ethOverMlppp = createBoolean("ethOverMlppp");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Long> maxE1Vc12CrossConnection = createNumber("maxE1Vc12CrossConnection", Long.class);

    public final NumberPath<Float> maxMbpsSwitching = createNumber("maxMbpsSwitching", Float.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode> multiplexingMode = createEnum("multiplexingMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode.class);

    public final NumberPath<Float> multiplexingRatio = createNumber("multiplexingRatio", Float.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> opticalMuxRatio = createNumber("opticalMuxRatio", Float.class);

    public final NumberPath<Float> powerThreshold = createNumber("powerThreshold", Float.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath switchingProviderEdge = createBoolean("switchingProviderEdge");

    public final NumberPath<Float> totalPower = createNumber("totalPower", Float.class);

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeModel = createString("typeModel");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvRouter(String variable) {
        super(InvRouter.class, forVariable(variable));
    }

    public QInvRouter(Path<? extends InvRouter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRouter(PathMetadata metadata) {
        super(InvRouter.class, metadata);
    }

}

