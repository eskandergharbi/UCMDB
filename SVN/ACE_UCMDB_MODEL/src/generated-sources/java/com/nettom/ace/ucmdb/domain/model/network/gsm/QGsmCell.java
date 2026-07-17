package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmCell is a Querydsl query type for GsmCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmCell extends EntityPathBase<GsmCell> {

    private static final long serialVersionUID = -1935799217L;

    public static final QGsmCell gsmCell = new QGsmCell("gsmCell");

    public final com.nettom.ace.ucmdb.domain.model.network.QCell _super = new com.nettom.ace.ucmdb.domain.model.network.QCell(this);

    public final StringPath allQoSResults = createString("allQoSResults");

    public final BooleanPath amrSupport = createBoolean("amrSupport");

    public final NumberPath<Float> averageCellTrput = createNumber("averageCellTrput", Float.class);

    public final NumberPath<Integer> bcc = createNumber("bcc", Integer.class);

    public final NumberPath<Float> blockingRateAmr = createNumber("blockingRateAmr", Float.class);

    public final NumberPath<Float> blockingRateNonAmr = createNumber("blockingRateNonAmr", Float.class);

    public final StringPath bts = createString("bts");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = _super.cellTechnology;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> cOverIDropThreshold = createNumber("cOverIDropThreshold", Long.class);

    public final NumberPath<Float> dropBLER = createNumber("dropBLER", Float.class);

    public final BooleanPath edgeEnabled = createBoolean("edgeEnabled");

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Float> gprsDlTrput100 = createNumber("gprsDlTrput100", Float.class);

    public final NumberPath<Float> gprsDlTrput95 = createNumber("gprsDlTrput95", Float.class);

    public final NumberPath<Float> gprsDlTrput98 = createNumber("gprsDlTrput98", Float.class);

    public final BooleanPath gprsEnabled = createBoolean("gprsEnabled");

    public final NumberPath<Float> gprsSystemIdleTime = createNumber("gprsSystemIdleTime", Float.class);

    public final StringPath gsmLocationArea = createString("gsmLocationArea");

    public final StringPath gsmRoutingArea = createString("gsmRoutingArea");

    public final StringPath hsn = createString("hsn");

    //inherited
    public final StringPath id = _super.id;

    public final BooleanPath inNRA = createBoolean("inNRA");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath maxCodingSchemeEDGE = createString("maxCodingSchemeEDGE");

    public final StringPath maxCodingSchemeGPRS = createString("maxCodingSchemeGPRS");

    //inherited
    public final NumberPath<Long> maxNb2GCells = _super.maxNb2GCells;

    //inherited
    public final NumberPath<Long> maxNb3GCells = _super.maxNb3GCells;

    //inherited
    public final NumberPath<Long> maxNb4GCells = _super.maxNb4GCells;

    public final NumberPath<Long> maxNbCsUsers = createNumber("maxNbCsUsers", Long.class);

    //inherited
    public final NumberPath<Float> maxNeighborDist2G = _super.maxNeighborDist2G;

    //inherited
    public final NumberPath<Float> maxNeighborDist3G = _super.maxNeighborDist3G;

    //inherited
    public final NumberPath<Float> maxNeighborDist4G = _super.maxNeighborDist4G;

    public final StringPath name = createString("name");

    public final StringPath nameWithinParent = createString("nameWithinParent");

    public final NumberPath<Long> nbAssignedPdch = createNumber("nbAssignedPdch", Long.class);

    public final NumberPath<Long> nbBcchSdcch = createNumber("nbBcchSdcch", Long.class);

    public final NumberPath<Float> nbErlangAverage = createNumber("nbErlangAverage", Float.class);

    public final NumberPath<Float> nbErlangAverageAmr = createNumber("nbErlangAverageAmr", Float.class);

    public final NumberPath<Float> nbErlangAverageNonAmr = createNumber("nbErlangAverageNonAmr", Float.class);

    public final NumberPath<Long> nbPagingChanPCH = createNumber("nbPagingChanPCH", Long.class);

    public final NumberPath<Long> nbPagingMsg = createNumber("nbPagingMsg", Long.class);

    public final NumberPath<Long> nbPreemption = createNumber("nbPreemption", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers100 = createNumber("nbSimActiveGprsUsers100", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers95 = createNumber("nbSimActiveGprsUsers95", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers98 = createNumber("nbSimActiveGprsUsers98", Long.class);

    public final NumberPath<Long> nbSimActivePdch100 = createNumber("nbSimActivePdch100", Long.class);

    public final NumberPath<Long> nbSimActivePdch95 = createNumber("nbSimActivePdch95", Long.class);

    public final NumberPath<Long> nbSimActivePdch98 = createNumber("nbSimActivePdch98", Long.class);

    public final NumberPath<Integer> ncc = createNumber("ncc", Integer.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final StringPath oldLocationArea = createString("oldLocationArea");

    public final StringPath oldRoutingArea = createString("oldRoutingArea");

    public final StringPath pcuCard = createString("pcuCard");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath simulationStable = createBoolean("simulationStable");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> targetBLER = createNumber("targetBLER", Float.class);

    public final NumberPath<Float> targetVoiceBlocking = createNumber("targetVoiceBlocking", Float.class);

    public final NumberPath<Float> trafficKbpsAverage = createNumber("trafficKbpsAverage", Float.class);

    public QGsmCell(String variable) {
        super(GsmCell.class, forVariable(variable));
    }

    public QGsmCell(Path<? extends GsmCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmCell(PathMetadata metadata) {
        super(GsmCell.class, metadata);
    }

}

