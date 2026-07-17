package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGMsc is a Querydsl query type for ThreeGMsc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGMsc extends EntityPathBase<ThreeGMsc> {

    private static final long serialVersionUID = -68708266L;

    public static final QThreeGMsc threeGMsc = new QThreeGMsc("threeGMsc");

    public final com.nettom.ace.ucmdb.domain.model.network.QMsc _super = new com.nettom.ace.ucmdb.domain.model.network.QMsc(this);

    //inherited
    public final BooleanPath canBtsOrNodeBCellsHaveDiffLA = _super.canBtsOrNodeBCellsHaveDiffLA;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Float> laOptAvgNbPagingMessagesPerPch = _super.laOptAvgNbPagingMessagesPerPch;

    //inherited
    public final BooleanPath laOptCan2GLAbeCreatedAndDeleted = _super.laOptCan2GLAbeCreatedAndDeleted;

    //inherited
    public final BooleanPath laOptCan3GLAbeCreatedAndDeleted = _super.laOptCan3GLAbeCreatedAndDeleted;

    //inherited
    public final BooleanPath laOptCanLAbeCreatedAndDeleted = _super.laOptCanLAbeCreatedAndDeleted;

    //inherited
    public final NumberPath<Float> laOptMaxCellsPerLA2TolerateHPB = _super.laOptMaxCellsPerLA2TolerateHPB;

    //inherited
    public final NumberPath<Long> laOptMaxNbChanges4each2GLA = _super.laOptMaxNbChanges4each2GLA;

    //inherited
    public final NumberPath<Long> laOptMaxNbChanges4each3GLA = _super.laOptMaxNbChanges4each3GLA;

    //inherited
    public final NumberPath<Long> laOptMaxNbChanges4eachLA = _super.laOptMaxNbChanges4eachLA;

    //inherited
    public final NumberPath<Float> laOptNbRePagingAttempPerMobile = _super.laOptNbRePagingAttempPerMobile;

    //inherited
    public final StringPath laOptPriority = _super.laOptPriority;

    //inherited
    public final NumberPath<Long> laOptReqNb2GLAinsideNRA = _super.laOptReqNb2GLAinsideNRA;

    //inherited
    public final NumberPath<Long> laOptReqNb2GLAoutsideNRA = _super.laOptReqNb2GLAoutsideNRA;

    //inherited
    public final NumberPath<Long> laOptReqNb3GLAinsideNRA = _super.laOptReqNb3GLAinsideNRA;

    //inherited
    public final NumberPath<Long> laOptReqNb3GLAoutsideNRA = _super.laOptReqNb3GLAoutsideNRA;

    //inherited
    public final NumberPath<Long> laOptReqNbLAinsideNRA = _super.laOptReqNbLAinsideNRA;

    //inherited
    public final NumberPath<Long> laOptReqNbLAoutsideNRA = _super.laOptReqNbLAoutsideNRA;

    //inherited
    public final NumberPath<Float> max2GNbErlangs = _super.max2GNbErlangs;

    //inherited
    public final NumberPath<Float> max3GNbErlangs = _super.max3GNbErlangs;

    //inherited
    public final NumberPath<Integer> maxBscs = _super.maxBscs;

    //inherited
    public final NumberPath<Long> maxNb2GCells = _super.maxNb2GCells;

    //inherited
    public final NumberPath<Long> maxNb2GCells4eachLA = _super.maxNb2GCells4eachLA;

    //inherited
    public final NumberPath<Long> maxNb2GCsSubscribers = _super.maxNb2GCsSubscribers;

    //inherited
    public final NumberPath<Long> maxNb3GCells = _super.maxNb3GCells;

    //inherited
    public final NumberPath<Long> maxNb3GCells4eachLA = _super.maxNb3GCells4eachLA;

    //inherited
    public final NumberPath<Long> maxNb3GCsSubscribers = _super.maxNb3GCsSubscribers;

    //inherited
    public final NumberPath<Long> maxNbBcchSdcch = _super.maxNbBcchSdcch;

    //inherited
    public final NumberPath<Long> maxNbBcchSdcch4eachLA = _super.maxNbBcchSdcch4eachLA;

    //inherited
    public final NumberPath<Long> maxNbCells = _super.maxNbCells;

    //inherited
    public final NumberPath<Long> maxNbCells4eachLA = _super.maxNbCells4eachLA;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers = _super.maxNbCsSubscribers;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers4each2GLA = _super.maxNbCsSubscribers4each2GLA;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers4each3GLA = _super.maxNbCsSubscribers4each3GLA;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers4eachLA = _super.maxNbCsSubscribers4eachLA;

    //inherited
    public final NumberPath<Float> maxNbErlangs = _super.maxNbErlangs;

    //inherited
    public final NumberPath<Float> maxNbErlangs4each2GLA = _super.maxNbErlangs4each2GLA;

    //inherited
    public final NumberPath<Float> maxNbErlangs4each3GLA = _super.maxNbErlangs4each3GLA;

    //inherited
    public final NumberPath<Long> maxNbErlangs4eachLA = _super.maxNbErlangs4eachLA;

    //inherited
    public final NumberPath<Long> maxNbTrx4eachLA = _super.maxNbTrx4eachLA;

    //inherited
    public final NumberPath<Long> maxNbTrxs = _super.maxNbTrxs;

    //inherited
    public final NumberPath<Integer> maxPagingCap = _super.maxPagingCap;

    //inherited
    public final NumberPath<Integer> maxRncs = _super.maxRncs;

    //inherited
    public final NumberPath<Long> msc2GSAOptMaxNbChanges = _super.msc2GSAOptMaxNbChanges;

    //inherited
    public final NumberPath<Long> msc3GSAOptMaxNbChanges = _super.msc3GSAOptMaxNbChanges;

    //inherited
    public final NumberPath<Integer> mscBhca = _super.mscBhca;

    //inherited
    public final BooleanPath mscPool = _super.mscPool;

    //inherited
    public final NumberPath<Long> mscSAOptMaxNbChanges = _super.mscSAOptMaxNbChanges;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath priority1APool = _super.priority1APool;

    //inherited
    public final StringPath priority2APool = _super.priority2APool;

    //inherited
    public final StringPath priority3APool = _super.priority3APool;

    //inherited
    public final StringPath priority4APool = _super.priority4APool;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Long> reqNbOf2GLA = _super.reqNbOf2GLA;

    //inherited
    public final NumberPath<Long> reqNbOf3GLA = _super.reqNbOf3GLA;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final BooleanPath supportsHsdpa = _super.supportsHsdpa;

    //inherited
    public final NumberPath<Float> trafficScaleFactor42GCells = _super.trafficScaleFactor42GCells;

    //inherited
    public final NumberPath<Float> trafficScaleFactor43GCells = _super.trafficScaleFactor43GCells;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QThreeGMsc(String variable) {
        super(ThreeGMsc.class, forVariable(variable));
    }

    public QThreeGMsc(Path<? extends ThreeGMsc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGMsc(PathMetadata metadata) {
        super(ThreeGMsc.class, metadata);
    }

}

