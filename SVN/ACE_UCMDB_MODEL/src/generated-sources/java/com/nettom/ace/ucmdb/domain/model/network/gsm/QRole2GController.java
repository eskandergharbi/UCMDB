package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole2GController is a Querydsl query type for Role2GController
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole2GController extends EntityPathBase<Role2GController> {

    private static final long serialVersionUID = 786173563L;

    public static final QRole2GController role2GController = new QRole2GController("role2GController");

    public final QBsc _super = new QBsc(this);

    //inherited
    public final NumberPath<Float> aMarginThreshold = _super.aMarginThreshold;

    //inherited
    public final NumberPath<Float> aterCsMarginThreshold = _super.aterCsMarginThreshold;

    //inherited
    public final NumberPath<Long> aterPsGbReqNbPcmChanBSFAlloc = _super.aterPsGbReqNbPcmChanBSFAlloc;

    //inherited
    public final NumberPath<Float> avgKbpsPerSubscriber = _super.avgKbpsPerSubscriber;

    //inherited
    public final NumberPath<Float> avgNbErlangPerSub = _super.avgNbErlangPerSub;

    //inherited
    public final NumberPath<Float> blockingRateOnAInterface = _super.blockingRateOnAInterface;

    //inherited
    public final NumberPath<Long> bscSAOptMaxNbChanges = _super.bscSAOptMaxNbChanges;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final NumberPath<Float> gbOverheadFactor = _super.gbOverheadFactor;

    //inherited
    public final BooleanPath gbPsTrafficAggSupp = _super.gbPsTrafficAggSupp;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Float> loadfactor4overloadedalarms = _super.loadfactor4overloadedalarms;

    //inherited
    public final BooleanPath locked = _super.locked;

    //inherited
    public final BooleanPath lockedForSAoptimization = _super.lockedForSAoptimization;

    //inherited
    public final NumberPath<Integer> maxNbAbisPorts = _super.maxNbAbisPorts;

    //inherited
    public final NumberPath<Long> maxNbAssignedPdch = _super.maxNbAssignedPdch;

    //inherited
    public final NumberPath<Integer> maxNbAterCsPorts = _super.maxNbAterCsPorts;

    //inherited
    public final NumberPath<Long> maxNbAterPsGbPorts = _super.maxNbAterPsGbPorts;

    //inherited
    public final NumberPath<Long> maxNbBcchSdcch = _super.maxNbBcchSdcch;

    //inherited
    public final NumberPath<Long> maxNbBts = _super.maxNbBts;

    //inherited
    public final NumberPath<Long> maxNbCells = _super.maxNbCells;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers = _super.maxNbCsSubscribers;

    //inherited
    public final NumberPath<Integer> maxNbE1 = _super.maxNbE1;

    //inherited
    public final NumberPath<Float> maxNbErlangs = _super.maxNbErlangs;

    //inherited
    public final NumberPath<Integer> maxNbEth = _super.maxNbEth;

    //inherited
    public final NumberPath<Float> maxNbLapbd16KpbsChannels = _super.maxNbLapbd16KpbsChannels;

    //inherited
    public final NumberPath<Long> maxNbPcuCards = _super.maxNbPcuCards;

    //inherited
    public final NumberPath<Long> maxNbPsSubscribers = _super.maxNbPsSubscribers;

    //inherited
    public final NumberPath<Integer> maxNbStm = _super.maxNbStm;

    //inherited
    public final NumberPath<Long> maxNbTrxs = _super.maxNbTrxs;

    //inherited
    public final NumberPath<Float> maxPagingCapacity = _super.maxPagingCapacity;

    //inherited
    public final NumberPath<Float> maxTrput = _super.maxTrput;

    //inherited
    public final NumberPath<Float> maxUplinkThroughput = _super.maxUplinkThroughput;

    //inherited
    public final StringPath mfs = _super.mfs;

    //inherited
    public final StringPath msc = _super.msc;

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
    public final StringPath sgsn = _super.sgsn;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final NumberPath<Float> trafficScaleFactor4Cells = _super.trafficScaleFactor4Cells;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QRole2GController(String variable) {
        super(Role2GController.class, forVariable(variable));
    }

    public QRole2GController(Path<? extends Role2GController> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole2GController(PathMetadata metadata) {
        super(Role2GController.class, metadata);
    }

}

