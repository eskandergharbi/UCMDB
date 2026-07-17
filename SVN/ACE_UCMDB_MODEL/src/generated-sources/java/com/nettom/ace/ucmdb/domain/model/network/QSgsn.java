package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSgsn is a Querydsl query type for Sgsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSgsn extends EntityPathBase<Sgsn> {

    private static final long serialVersionUID = -1769697386L;

    public static final QSgsn sgsn = new QSgsn("sgsn");

    public final BooleanPath canBtsOrNodeBCellsHaveDiffRA = createBoolean("canBtsOrNodeBCellsHaveDiffRA");

    public final BooleanPath canRASpreadOverMoreThan1BscRnc = createBoolean("canRASpreadOverMoreThan1BscRnc");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath ggsn = createString("ggsn");

    public final NumberPath<Float> gprsDlTrputSimulation100 = createNumber("gprsDlTrputSimulation100", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation95 = createNumber("gprsDlTrputSimulation95", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation98 = createNumber("gprsDlTrputSimulation98", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> maxAttachedSubscribers = createNumber("maxAttachedSubscribers", Integer.class);

    public final NumberPath<Integer> maxNb2gCells = createNumber("maxNb2gCells", Integer.class);

    public final NumberPath<Integer> maxNb2gPsSubscribers = createNumber("maxNb2gPsSubscribers", Integer.class);

    public final NumberPath<Float> maxNb2gThroughput = createNumber("maxNb2gThroughput", Float.class);

    public final NumberPath<Integer> maxNb3gCells = createNumber("maxNb3gCells", Integer.class);

    public final NumberPath<Integer> maxNb3gPsSubscribers = createNumber("maxNb3gPsSubscribers", Integer.class);

    public final NumberPath<Float> maxNb3gThroughput = createNumber("maxNb3gThroughput", Float.class);

    public final NumberPath<Integer> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Integer.class);

    public final NumberPath<Long> maxNbAssignedPdch4eachRA = createNumber("maxNbAssignedPdch4eachRA", Long.class);

    public final NumberPath<Integer> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Integer.class);

    public final NumberPath<Long> maxNbBcchSdcch4eachRA = createNumber("maxNbBcchSdcch4eachRA", Long.class);

    public final NumberPath<Long> maxNbCells4each2GRA = createNumber("maxNbCells4each2GRA", Long.class);

    public final NumberPath<Long> maxNbCells4each3GRA = createNumber("maxNbCells4each3GRA", Long.class);

    public final NumberPath<Integer> maxNbOfBscs = createNumber("maxNbOfBscs", Integer.class);

    public final NumberPath<Integer> maxNbOfRncs = createNumber("maxNbOfRncs", Integer.class);

    public final NumberPath<Long> maxNbPsSubscribers4each2GRA = createNumber("maxNbPsSubscribers4each2GRA", Long.class);

    public final NumberPath<Long> maxNbPsSubscribers4each3GRA = createNumber("maxNbPsSubscribers4each3GRA", Long.class);

    public final NumberPath<Long> maxNbTrx4eachRA = createNumber("maxNbTrx4eachRA", Long.class);

    public final NumberPath<Integer> maxNbTrxs = createNumber("maxNbTrxs", Integer.class);

    public final NumberPath<Integer> maxPagCapacity = createNumber("maxPagCapacity", Integer.class);

    public final NumberPath<Float> maxThroughput = createNumber("maxThroughput", Float.class);

    public final NumberPath<Float> maxTrputKbps4each2GRA = createNumber("maxTrputKbps4each2GRA", Float.class);

    public final NumberPath<Float> maxTrputKbps4each3GRA = createNumber("maxTrputKbps4each3GRA", Float.class);

    public final BooleanPath must2GRAbeSubsetsOf2GLA = createBoolean("must2GRAbeSubsetsOf2GLA");

    public final BooleanPath must3GRAbeSubsetsOf3GLA = createBoolean("must3GRAbeSubsetsOf3GLA");

    public final BooleanPath mustRAbeSubsetsOfLA = createBoolean("mustRAbeSubsetsOfLA");

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbSimActiveGprsUsers100 = createNumber("nbSimActiveGprsUsers100", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers95 = createNumber("nbSimActiveGprsUsers95", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers98 = createNumber("nbSimActiveGprsUsers98", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers100 = createNumber("nbSimHsdpaUsers100", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers95 = createNumber("nbSimHsdpaUsers95", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers98 = createNumber("nbSimHsdpaUsers98", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers100 = createNumber("nbSimUmtsPsUsers100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers95 = createNumber("nbSimUmtsPsUsers95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers98 = createNumber("nbSimUmtsPsUsers98", Long.class);

    public final StringPath objectId = createString("objectId");

    public final BooleanPath poolSgsn = createBoolean("poolSgsn");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> psDlTrput100 = createNumber("psDlTrput100", Float.class);

    public final NumberPath<Float> psDlTrput95 = createNumber("psDlTrput95", Float.class);

    public final NumberPath<Float> psDlTrput98 = createNumber("psDlTrput98", Float.class);

    public final NumberPath<Float> raOptAvgNbPagingMessagesPerPch = createNumber("raOptAvgNbPagingMessagesPerPch", Float.class);

    public final BooleanPath raOptCan2GRAbeCreatedAndDeleted = createBoolean("raOptCan2GRAbeCreatedAndDeleted");

    public final BooleanPath raOptCan3GRAbeCreatedAndDeleted = createBoolean("raOptCan3GRAbeCreatedAndDeleted");

    public final NumberPath<Long> raOptMaxNbChanges4each2GRA = createNumber("raOptMaxNbChanges4each2GRA", Long.class);

    public final NumberPath<Long> raOptMaxNbChanges4each3GRA = createNumber("raOptMaxNbChanges4each3GRA", Long.class);

    public final NumberPath<Float> raOptNbRePagingAttmptPerMobile = createNumber("raOptNbRePagingAttmptPerMobile", Float.class);

    public final StringPath raOptPriority = createString("raOptPriority");

    public final NumberPath<Long> raOptReqNbOf2GRA = createNumber("raOptReqNbOf2GRA", Long.class);

    public final NumberPath<Long> raOptReqNbOf3GRA = createNumber("raOptReqNbOf3GRA", Long.class);

    public final StringPath site = createString("site");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Float> trafficScaleFactor42GCells = createNumber("trafficScaleFactor42GCells", Float.class);

    public final NumberPath<Float> trafficScaleFactor43GCells = createNumber("trafficScaleFactor43GCells", Float.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QSgsn(String variable) {
        super(Sgsn.class, forVariable(variable));
    }

    public QSgsn(Path<? extends Sgsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSgsn(PathMetadata metadata) {
        super(Sgsn.class, metadata);
    }

}

