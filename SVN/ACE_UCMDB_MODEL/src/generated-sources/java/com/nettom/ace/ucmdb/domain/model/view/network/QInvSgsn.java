package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSgsn is a Querydsl query type for InvSgsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSgsn extends EntityPathBase<InvSgsn> {

    private static final long serialVersionUID = -1468602594L;

    public static final QInvSgsn invSgsn = new QInvSgsn("invSgsn");

    public final BooleanPath canBtsOrNodeBCellsHaveDiffRA = createBoolean("canBtsOrNodeBCellsHaveDiffRA");

    public final BooleanPath canRASpreadOverMoreThan1BscRnc = createBoolean("canRASpreadOverMoreThan1BscRnc");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath ggsn = createString("ggsn");

    public final NumberPath<Float> gprsDlTrputSimulation100 = createNumber("gprsDlTrputSimulation100", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation95 = createNumber("gprsDlTrputSimulation95", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation98 = createNumber("gprsDlTrputSimulation98", Float.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Double> maxAttachedSubscribers = createNumber("maxAttachedSubscribers", Double.class);

    public final NumberPath<Double> maxNb2gCells = createNumber("maxNb2gCells", Double.class);

    public final NumberPath<Double> maxNb2gPsSubscribers = createNumber("maxNb2gPsSubscribers", Double.class);

    public final NumberPath<Double> maxNb2gThroughput = createNumber("maxNb2gThroughput", Double.class);

    public final NumberPath<Double> maxNb3gCells = createNumber("maxNb3gCells", Double.class);

    public final NumberPath<Double> maxNb3gPsSubscribers = createNumber("maxNb3gPsSubscribers", Double.class);

    public final NumberPath<Double> maxNb3gThroughput = createNumber("maxNb3gThroughput", Double.class);

    public final NumberPath<Double> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Double.class);

    public final NumberPath<Double> maxNbAssignedPdch4eachRA = createNumber("maxNbAssignedPdch4eachRA", Double.class);

    public final NumberPath<Double> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Double.class);

    public final NumberPath<Double> maxNbBcchSdcch4eachRA = createNumber("maxNbBcchSdcch4eachRA", Double.class);

    public final NumberPath<Double> maxNbCells4each2GRA = createNumber("maxNbCells4each2GRA", Double.class);

    public final NumberPath<Double> maxNbCells4each3GRA = createNumber("maxNbCells4each3GRA", Double.class);

    public final NumberPath<Double> maxNbOfBscs = createNumber("maxNbOfBscs", Double.class);

    public final NumberPath<Double> maxNbOfRncs = createNumber("maxNbOfRncs", Double.class);

    public final NumberPath<Double> maxNbPsSubscribers4each2GRA = createNumber("maxNbPsSubscribers4each2GRA", Double.class);

    public final NumberPath<Double> maxNbPsSubscribers4each3GRA = createNumber("maxNbPsSubscribers4each3GRA", Double.class);

    public final NumberPath<Double> maxNbTrx4eachRA = createNumber("maxNbTrx4eachRA", Double.class);

    public final NumberPath<Double> maxNbTrxs = createNumber("maxNbTrxs", Double.class);

    public final NumberPath<Double> maxPagCapacity = createNumber("maxPagCapacity", Double.class);

    public final NumberPath<Double> maxThroughput = createNumber("maxThroughput", Double.class);

    public final NumberPath<Double> maxTrputKbps4each2GRA = createNumber("maxTrputKbps4each2GRA", Double.class);

    public final NumberPath<Double> maxTrputKbps4each3GRA = createNumber("maxTrputKbps4each3GRA", Double.class);

    public final StringPath mfspiece_objectid = createString("mfspiece_objectid");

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

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final BooleanPath poolSgsn = createBoolean("poolSgsn");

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

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Float> trafficScaleFactor42GCells = createNumber("trafficScaleFactor42GCells", Float.class);

    public final NumberPath<Float> trafficScaleFactor43GCells = createNumber("trafficScaleFactor43GCells", Float.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvSgsn(String variable) {
        super(InvSgsn.class, forVariable(variable));
    }

    public QInvSgsn(Path<? extends InvSgsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSgsn(PathMetadata metadata) {
        super(InvSgsn.class, metadata);
    }

}

