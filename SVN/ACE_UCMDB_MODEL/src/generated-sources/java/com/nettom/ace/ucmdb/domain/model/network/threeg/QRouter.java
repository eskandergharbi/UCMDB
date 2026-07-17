package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouter is a Querydsl query type for Router
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouter extends EntityPathBase<Router> {

    private static final long serialVersionUID = -1601672569L;

    public static final QRouter router = new QRouter("router");

    public final NumberPath<Long> af11BwPriority = createNumber("af11BwPriority", Long.class);

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12BwPriority = createNumber("af12BwPriority", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Long> beBwPriority = createNumber("beBwPriority", Long.class);

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final BooleanPath ethOverMlppp = createBoolean("ethOverMlppp");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final NumberPath<Long> maxE1Vc12CrossConnection = createNumber("maxE1Vc12CrossConnection", Long.class);

    public final NumberPath<Float> maxMbpsSwitching = createNumber("maxMbpsSwitching", Float.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode> multiplexingMode = createEnum("multiplexingMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode.class);

    public final NumberPath<Float> multiplexingRatio = createNumber("multiplexingRatio", Float.class);

    public final NumberPath<Float> muxParam1 = createNumber("muxParam1", Float.class);

    public final NumberPath<Float> muxParam2 = createNumber("muxParam2", Float.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> opticalMuxRatio = createNumber("opticalMuxRatio", Float.class);

    public final NumberPath<Float> powerThreshold = createNumber("powerThreshold", Float.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final BooleanPath switchingProviderEdge = createBoolean("switchingProviderEdge");

    public final NumberPath<Float> totalPower = createNumber("totalPower", Float.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QRouter(String variable) {
        super(Router.class, forVariable(variable));
    }

    public QRouter(Path<? extends Router> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouter(PathMetadata metadata) {
        super(Router.class, metadata);
    }

}

