package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMsc is a Querydsl query type for InvMsc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMsc extends EntityPathBase<InvMsc> {

    private static final long serialVersionUID = 783904302L;

    public static final QInvMsc invMsc = new QInvMsc("invMsc");

    public final BooleanPath canBtsOrNodeBCellsHaveDiffLA = createBoolean("canBtsOrNodeBCellsHaveDiffLA");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> laOptAvgNbPagingMessagesPerPch = createNumber("laOptAvgNbPagingMessagesPerPch", Long.class);

    public final BooleanPath laOptCan2GLAbeCreatedAndDeleted = createBoolean("laOptCan2GLAbeCreatedAndDeleted");

    public final BooleanPath laOptCan3GLAbeCreatedAndDeleted = createBoolean("laOptCan3GLAbeCreatedAndDeleted");

    public final BooleanPath laOptCanLAbeCreatedAndDeleted = createBoolean("laOptCanLAbeCreatedAndDeleted");

    public final NumberPath<Long> laOptMaxCellsPerLA2TolerateHPB = createNumber("laOptMaxCellsPerLA2TolerateHPB", Long.class);

    public final NumberPath<Long> laOptMaxNbChanges4each2GLA = createNumber("laOptMaxNbChanges4each2GLA", Long.class);

    public final NumberPath<Long> laOptMaxNbChanges4each3GLA = createNumber("laOptMaxNbChanges4each3GLA", Long.class);

    public final NumberPath<Long> laOptMaxNbChanges4eachLA = createNumber("laOptMaxNbChanges4eachLA", Long.class);

    public final NumberPath<Long> laOptNbRePagingAttempPerMobile = createNumber("laOptNbRePagingAttempPerMobile", Long.class);

    public final StringPath laOptPriority = createString("laOptPriority");

    public final NumberPath<Long> laOptReqNb2GLAinsideNRA = createNumber("laOptReqNb2GLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb2GLAoutsideNRA = createNumber("laOptReqNb2GLAoutsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb3GLAinsideNRA = createNumber("laOptReqNb3GLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNb3GLAoutsideNRA = createNumber("laOptReqNb3GLAoutsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNbLAinsideNRA = createNumber("laOptReqNbLAinsideNRA", Long.class);

    public final NumberPath<Long> laOptReqNbLAoutsideNRA = createNumber("laOptReqNbLAoutsideNRA", Long.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Double> max2GNbErlangs = createNumber("max2GNbErlangs", Double.class);

    public final NumberPath<Double> max3GNbErlangs = createNumber("max3GNbErlangs", Double.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Double> maxNb2GCells = createNumber("maxNb2GCells", Double.class);

    public final NumberPath<Double> maxNb2GCells4eachLA = createNumber("maxNb2GCells4eachLA", Double.class);

    public final NumberPath<Double> maxNb2GCsSubscribers = createNumber("maxNb2GCsSubscribers", Double.class);

    public final NumberPath<Double> maxNb3GCells = createNumber("maxNb3GCells", Double.class);

    public final NumberPath<Double> maxNb3GCells4eachLA = createNumber("maxNb3GCells4eachLA", Double.class);

    public final NumberPath<Double> maxNb3GCsSubscribers = createNumber("maxNb3GCsSubscribers", Double.class);

    public final NumberPath<Double> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Double.class);

    public final NumberPath<Double> maxNbBcchSdcch4eachLA = createNumber("maxNbBcchSdcch4eachLA", Double.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Long> maxNbCells4eachLA = createNumber("maxNbCells4eachLA", Long.class);

    public final NumberPath<Double> maxNbCsSubscribers = createNumber("maxNbCsSubscribers", Double.class);

    public final NumberPath<Double> maxNbCsSubscribers4each2GLA = createNumber("maxNbCsSubscribers4each2GLA", Double.class);

    public final NumberPath<Double> maxNbCsSubscribers4each3GLA = createNumber("maxNbCsSubscribers4each3GLA", Double.class);

    public final NumberPath<Long> maxNbCsSubscribers4eachLA = createNumber("maxNbCsSubscribers4eachLA", Long.class);

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> maxNbErlangs4each2GLA = createNumber("maxNbErlangs4each2GLA", Double.class);

    public final NumberPath<Double> maxNbErlangs4each3GLA = createNumber("maxNbErlangs4each3GLA", Double.class);

    public final NumberPath<Long> maxNbErlangs4eachLA = createNumber("maxNbErlangs4eachLA", Long.class);

    public final NumberPath<Double> maxNbTrx4eachLA = createNumber("maxNbTrx4eachLA", Double.class);

    public final NumberPath<Double> maxNbTrxs = createNumber("maxNbTrxs", Double.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Long> msc2GSAOptMaxNbChanges = createNumber("msc2GSAOptMaxNbChanges", Long.class);

    public final NumberPath<Long> msc3GSAOptMaxNbChanges = createNumber("msc3GSAOptMaxNbChanges", Long.class);

    public final NumberPath<Integer> mscBhca = createNumber("mscBhca", Integer.class);

    public final BooleanPath mscPool = createBoolean("mscPool");

    public final NumberPath<Long> mscSAOptMaxNbChanges = createNumber("mscSAOptMaxNbChanges", Long.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath priority1APool = createString("priority1APool");

    public final StringPath priority2APool = createString("priority2APool");

    public final StringPath priority3APool = createString("priority3APool");

    public final StringPath priority4APool = createString("priority4APool");

    public final NumberPath<Long> reqNbOf2GLA = createNumber("reqNbOf2GLA", Long.class);

    public final NumberPath<Long> reqNbOf3GLA = createNumber("reqNbOf3GLA", Long.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Double> trafficScaleFactor42GCells = createNumber("trafficScaleFactor42GCells", Double.class);

    public final NumberPath<Double> trafficScaleFactor43GCells = createNumber("trafficScaleFactor43GCells", Double.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvMsc(String variable) {
        super(InvMsc.class, forVariable(variable));
    }

    public QInvMsc(Path<? extends InvMsc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMsc(PathMetadata metadata) {
        super(InvMsc.class, metadata);
    }

}

