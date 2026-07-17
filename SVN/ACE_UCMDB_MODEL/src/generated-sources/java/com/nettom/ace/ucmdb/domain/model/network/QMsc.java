package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMsc is a Querydsl query type for Msc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMsc extends EntityPathBase<Msc> {

    private static final long serialVersionUID = -57092426L;

    public static final QMsc msc = new QMsc("msc");

    public final BooleanPath canBtsOrNodeBCellsHaveDiffLA = createBoolean("canBtsOrNodeBCellsHaveDiffLA");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Float> laOptAvgNbPagingMessagesPerPch = createNumber("laOptAvgNbPagingMessagesPerPch", Float.class);

    public final BooleanPath laOptCan2GLAbeCreatedAndDeleted = createBoolean("laOptCan2GLAbeCreatedAndDeleted");

    public final BooleanPath laOptCan3GLAbeCreatedAndDeleted = createBoolean("laOptCan3GLAbeCreatedAndDeleted");

    public final BooleanPath laOptCanLAbeCreatedAndDeleted = createBoolean("laOptCanLAbeCreatedAndDeleted");

    public final NumberPath<Float> laOptMaxCellsPerLA2TolerateHPB = createNumber("laOptMaxCellsPerLA2TolerateHPB", Float.class);

    public final NumberPath<Long> laOptMaxNbChanges4each2GLA = createNumber("laOptMaxNbChanges4each2GLA", Long.class);

    public final NumberPath<Long> laOptMaxNbChanges4each3GLA = createNumber("laOptMaxNbChanges4each3GLA", Long.class);

    public final NumberPath<Long> laOptMaxNbChanges4eachLA = createNumber("laOptMaxNbChanges4eachLA", Long.class);

    public final NumberPath<Float> laOptNbRePagingAttempPerMobile = createNumber("laOptNbRePagingAttempPerMobile", Float.class);

    public final StringPath laOptPriority = createString("laOptPriority");

    public final NumberPath<Long> laOptReqNb2GLAinsideNRA = createNumber("laOptReqNb2GLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb2GLAoutsideNRA = createNumber("laOptReqNb2GLAoutsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb3GLAinsideNRA = createNumber("laOptReqNb3GLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb3GLAoutsideNRA = createNumber("laOptReqNb3GLAoutsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNbLAinsideNRA = createNumber("laOptReqNbLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNbLAoutsideNRA = createNumber("laOptReqNbLAoutsideNRA", Long.class);

    public final NumberPath<Float> max2GNbErlangs = createNumber("max2GNbErlangs", Float.class);

    public final NumberPath<Float> max3GNbErlangs = createNumber("max3GNbErlangs", Float.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Long> maxNb2GCells = createNumber("maxNb2GCells", Long.class);

    public final NumberPath<Long> maxNb2GCells4eachLA = createNumber("maxNb2GCells4eachLA", Long.class);

    public final NumberPath<Long> maxNb2GCsSubscribers = createNumber("maxNb2GCsSubscribers", Long.class);

    public final NumberPath<Long> maxNb3GCells = createNumber("maxNb3GCells", Long.class);

    public final NumberPath<Long> maxNb3GCells4eachLA = createNumber("maxNb3GCells4eachLA", Long.class);

    public final NumberPath<Long> maxNb3GCsSubscribers = createNumber("maxNb3GCsSubscribers", Long.class);

    public final NumberPath<Long> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Long.class);

    public final NumberPath<Long> maxNbBcchSdcch4eachLA = createNumber("maxNbBcchSdcch4eachLA", Long.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Long> maxNbCells4eachLA = createNumber("maxNbCells4eachLA", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers = createNumber("maxNbCsSubscribers", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers4each2GLA = createNumber("maxNbCsSubscribers4each2GLA", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers4each3GLA = createNumber("maxNbCsSubscribers4each3GLA", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers4eachLA = createNumber("maxNbCsSubscribers4eachLA", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Float> maxNbErlangs4each2GLA = createNumber("maxNbErlangs4each2GLA", Float.class);

    public final NumberPath<Float> maxNbErlangs4each3GLA = createNumber("maxNbErlangs4each3GLA", Float.class);

    public final NumberPath<Long> maxNbErlangs4eachLA = createNumber("maxNbErlangs4eachLA", Long.class);

    public final NumberPath<Long> maxNbTrx4eachLA = createNumber("maxNbTrx4eachLA", Long.class);

    public final NumberPath<Long> maxNbTrxs = createNumber("maxNbTrxs", Long.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Long> msc2GSAOptMaxNbChanges = createNumber("msc2GSAOptMaxNbChanges", Long.class);

    public final NumberPath<Long> msc3GSAOptMaxNbChanges = createNumber("msc3GSAOptMaxNbChanges", Long.class);

    public final NumberPath<Integer> mscBhca = createNumber("mscBhca", Integer.class);

    public final BooleanPath mscPool = createBoolean("mscPool");

    public final NumberPath<Long> mscSAOptMaxNbChanges = createNumber("mscSAOptMaxNbChanges", Long.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath priority1APool = createString("priority1APool");

    public final StringPath priority2APool = createString("priority2APool");

    public final StringPath priority3APool = createString("priority3APool");

    public final StringPath priority4APool = createString("priority4APool");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> reqNbOf2GLA = createNumber("reqNbOf2GLA", Long.class);

    public final NumberPath<Long> reqNbOf3GLA = createNumber("reqNbOf3GLA", Long.class);

    public final StringPath site = createString("site");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Float> trafficScaleFactor42GCells = createNumber("trafficScaleFactor42GCells", Float.class);

    public final NumberPath<Float> trafficScaleFactor43GCells = createNumber("trafficScaleFactor43GCells", Float.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMsc(String variable) {
        super(Msc.class, forVariable(variable));
    }

    public QMsc(Path<? extends Msc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMsc(PathMetadata metadata) {
        super(Msc.class, metadata);
    }

}

