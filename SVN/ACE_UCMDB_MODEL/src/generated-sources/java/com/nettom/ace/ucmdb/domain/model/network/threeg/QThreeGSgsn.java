package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGSgsn is a Querydsl query type for ThreeGSgsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGSgsn extends EntityPathBase<ThreeGSgsn> {

    private static final long serialVersionUID = -2129788426L;

    public static final QThreeGSgsn threeGSgsn = new QThreeGSgsn("threeGSgsn");

    public final com.nettom.ace.ucmdb.domain.model.network.QSgsn _super = new com.nettom.ace.ucmdb.domain.model.network.QSgsn(this);

    //inherited
    public final BooleanPath canBtsOrNodeBCellsHaveDiffRA = _super.canBtsOrNodeBCellsHaveDiffRA;

    //inherited
    public final BooleanPath canRASpreadOverMoreThan1BscRnc = _super.canRASpreadOverMoreThan1BscRnc;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final StringPath ggsn = _super.ggsn;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation100 = _super.gprsDlTrputSimulation100;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation95 = _super.gprsDlTrputSimulation95;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation98 = _super.gprsDlTrputSimulation98;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Integer> maxAttachedSubscribers = _super.maxAttachedSubscribers;

    //inherited
    public final NumberPath<Integer> maxNb2gCells = _super.maxNb2gCells;

    //inherited
    public final NumberPath<Integer> maxNb2gPsSubscribers = _super.maxNb2gPsSubscribers;

    //inherited
    public final NumberPath<Float> maxNb2gThroughput = _super.maxNb2gThroughput;

    //inherited
    public final NumberPath<Integer> maxNb3gCells = _super.maxNb3gCells;

    //inherited
    public final NumberPath<Integer> maxNb3gPsSubscribers = _super.maxNb3gPsSubscribers;

    //inherited
    public final NumberPath<Float> maxNb3gThroughput = _super.maxNb3gThroughput;

    //inherited
    public final NumberPath<Integer> maxNbAssignedPdch = _super.maxNbAssignedPdch;

    //inherited
    public final NumberPath<Long> maxNbAssignedPdch4eachRA = _super.maxNbAssignedPdch4eachRA;

    //inherited
    public final NumberPath<Integer> maxNbBcchSdcch = _super.maxNbBcchSdcch;

    //inherited
    public final NumberPath<Long> maxNbBcchSdcch4eachRA = _super.maxNbBcchSdcch4eachRA;

    //inherited
    public final NumberPath<Long> maxNbCells4each2GRA = _super.maxNbCells4each2GRA;

    //inherited
    public final NumberPath<Long> maxNbCells4each3GRA = _super.maxNbCells4each3GRA;

    //inherited
    public final NumberPath<Integer> maxNbOfBscs = _super.maxNbOfBscs;

    //inherited
    public final NumberPath<Integer> maxNbOfRncs = _super.maxNbOfRncs;

    //inherited
    public final NumberPath<Long> maxNbPsSubscribers4each2GRA = _super.maxNbPsSubscribers4each2GRA;

    //inherited
    public final NumberPath<Long> maxNbPsSubscribers4each3GRA = _super.maxNbPsSubscribers4each3GRA;

    //inherited
    public final NumberPath<Long> maxNbTrx4eachRA = _super.maxNbTrx4eachRA;

    //inherited
    public final NumberPath<Integer> maxNbTrxs = _super.maxNbTrxs;

    //inherited
    public final NumberPath<Integer> maxPagCapacity = _super.maxPagCapacity;

    //inherited
    public final NumberPath<Float> maxThroughput = _super.maxThroughput;

    //inherited
    public final NumberPath<Float> maxTrputKbps4each2GRA = _super.maxTrputKbps4each2GRA;

    //inherited
    public final NumberPath<Float> maxTrputKbps4each3GRA = _super.maxTrputKbps4each3GRA;

    //inherited
    public final BooleanPath must2GRAbeSubsetsOf2GLA = _super.must2GRAbeSubsetsOf2GLA;

    //inherited
    public final BooleanPath must3GRAbeSubsetsOf3GLA = _super.must3GRAbeSubsetsOf3GLA;

    //inherited
    public final BooleanPath mustRAbeSubsetsOfLA = _super.mustRAbeSubsetsOfLA;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers100 = _super.nbSimActiveGprsUsers100;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers95 = _super.nbSimActiveGprsUsers95;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers98 = _super.nbSimActiveGprsUsers98;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers100 = _super.nbSimHsdpaUsers100;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers95 = _super.nbSimHsdpaUsers95;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers98 = _super.nbSimHsdpaUsers98;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers100 = _super.nbSimUmtsPsUsers100;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers95 = _super.nbSimUmtsPsUsers95;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers98 = _super.nbSimUmtsPsUsers98;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final BooleanPath poolSgsn = _super.poolSgsn;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Float> psDlTrput100 = _super.psDlTrput100;

    //inherited
    public final NumberPath<Float> psDlTrput95 = _super.psDlTrput95;

    //inherited
    public final NumberPath<Float> psDlTrput98 = _super.psDlTrput98;

    //inherited
    public final NumberPath<Float> raOptAvgNbPagingMessagesPerPch = _super.raOptAvgNbPagingMessagesPerPch;

    //inherited
    public final BooleanPath raOptCan2GRAbeCreatedAndDeleted = _super.raOptCan2GRAbeCreatedAndDeleted;

    //inherited
    public final BooleanPath raOptCan3GRAbeCreatedAndDeleted = _super.raOptCan3GRAbeCreatedAndDeleted;

    //inherited
    public final NumberPath<Long> raOptMaxNbChanges4each2GRA = _super.raOptMaxNbChanges4each2GRA;

    //inherited
    public final NumberPath<Long> raOptMaxNbChanges4each3GRA = _super.raOptMaxNbChanges4each3GRA;

    //inherited
    public final NumberPath<Float> raOptNbRePagingAttmptPerMobile = _super.raOptNbRePagingAttmptPerMobile;

    //inherited
    public final StringPath raOptPriority = _super.raOptPriority;

    //inherited
    public final NumberPath<Long> raOptReqNbOf2GRA = _super.raOptReqNbOf2GRA;

    //inherited
    public final NumberPath<Long> raOptReqNbOf3GRA = _super.raOptReqNbOf3GRA;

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

    public QThreeGSgsn(String variable) {
        super(ThreeGSgsn.class, forVariable(variable));
    }

    public QThreeGSgsn(Path<? extends ThreeGSgsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGSgsn(PathMetadata metadata) {
        super(ThreeGSgsn.class, metadata);
    }

}

