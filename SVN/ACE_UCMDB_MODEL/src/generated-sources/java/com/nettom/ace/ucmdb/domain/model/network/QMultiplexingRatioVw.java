package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMultiplexingRatioVw is a Querydsl query type for MultiplexingRatioVw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMultiplexingRatioVw extends EntityPathBase<MultiplexingRatioVw> {

    private static final long serialVersionUID = 716609931L;

    public static final QMultiplexingRatioVw multiplexingRatioVw = new QMultiplexingRatioVw("multiplexingRatioVw");

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode> multiplexingMode = createEnum("multiplexingMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode.class);

    public final NumberPath<Float> multiplexingRatio = createNumber("multiplexingRatio", Float.class);

    public final NumberPath<Float> muxParam1 = createNumber("muxParam1", Float.class);

    public final NumberPath<Float> muxParam2 = createNumber("muxParam2", Float.class);

    public final StringPath neType = createString("neType");

    public final StringPath objectId = createString("objectId");

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public QMultiplexingRatioVw(String variable) {
        super(MultiplexingRatioVw.class, forVariable(variable));
    }

    public QMultiplexingRatioVw(Path<? extends MultiplexingRatioVw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMultiplexingRatioVw(PathMetadata metadata) {
        super(MultiplexingRatioVw.class, metadata);
    }

}

