package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBsc is a Querydsl query type for Bsc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBsc extends EntityPathBase<Bsc> {

    private static final long serialVersionUID = 575105662L;

    public static final QBsc bsc = new QBsc("bsc");

    public final NumberPath<Float> aMarginThreshold = createNumber("aMarginThreshold", Float.class);

    public final NumberPath<Float> aterCsMarginThreshold = createNumber("aterCsMarginThreshold", Float.class);

    public final NumberPath<Long> aterPsGbReqNbPcmChanBSFAlloc = createNumber("aterPsGbReqNbPcmChanBSFAlloc", Long.class);

    public final NumberPath<Float> avgKbpsPerSubscriber = createNumber("avgKbpsPerSubscriber", Float.class);

    public final NumberPath<Float> avgNbErlangPerSub = createNumber("avgNbErlangPerSub", Float.class);

    public final NumberPath<Float> blockingRateOnAInterface = createNumber("blockingRateOnAInterface", Float.class);

    public final NumberPath<Long> bscSAOptMaxNbChanges = createNumber("bscSAOptMaxNbChanges", Long.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gbOverheadFactor = createNumber("gbOverheadFactor", Float.class);

    public final BooleanPath gbPsTrafficAggSupp = createBoolean("gbPsTrafficAggSupp");

    public final StringPath id = createString("id");

    public final NumberPath<Float> loadfactor4overloadedalarms = createNumber("loadfactor4overloadedalarms", Float.class);

    public final BooleanPath locked = createBoolean("locked");

    public final BooleanPath lockedForSAoptimization = createBoolean("lockedForSAoptimization");

    public final NumberPath<Integer> maxNbAbisPorts = createNumber("maxNbAbisPorts", Integer.class);

    public final NumberPath<Long> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Long.class);

    public final NumberPath<Integer> maxNbAterCsPorts = createNumber("maxNbAterCsPorts", Integer.class);

    public final NumberPath<Long> maxNbAterPsGbPorts = createNumber("maxNbAterPsGbPorts", Long.class);

    public final NumberPath<Long> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Long.class);

    public final NumberPath<Long> maxNbBts = createNumber("maxNbBts", Long.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers = createNumber("maxNbCsSubscribers", Long.class);

    public final NumberPath<Integer> maxNbE1 = createNumber("maxNbE1", Integer.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Integer> maxNbEth = createNumber("maxNbEth", Integer.class);

    public final NumberPath<Float> maxNbLapbd16KpbsChannels = createNumber("maxNbLapbd16KpbsChannels", Float.class);

    public final NumberPath<Long> maxNbPcuCards = createNumber("maxNbPcuCards", Long.class);

    public final NumberPath<Long> maxNbPsSubscribers = createNumber("maxNbPsSubscribers", Long.class);

    public final NumberPath<Integer> maxNbStm = createNumber("maxNbStm", Integer.class);

    public final NumberPath<Long> maxNbTrxs = createNumber("maxNbTrxs", Long.class);

    public final NumberPath<Float> maxPagingCapacity = createNumber("maxPagingCapacity", Float.class);

    public final NumberPath<Float> maxTrput = createNumber("maxTrput", Float.class);

    public final NumberPath<Float> maxUplinkThroughput = createNumber("maxUplinkThroughput", Float.class);

    public final StringPath mfs = createString("mfs");

    public final StringPath msc = createString("msc");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath sgsn = createString("sgsn");

    public final StringPath site = createString("site");

    public final NumberPath<Float> trafficScaleFactor4Cells = createNumber("trafficScaleFactor4Cells", Float.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QBsc(String variable) {
        super(Bsc.class, forVariable(variable));
    }

    public QBsc(Path<? extends Bsc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBsc(PathMetadata metadata) {
        super(Bsc.class, metadata);
    }

}

