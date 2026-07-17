package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBts is a Querydsl query type for Bts
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBts extends EntityPathBase<Bts> {

    private static final long serialVersionUID = 575105709L;

    public static final QBts bts = new QBts("bts");

    public final StringPath bsc = createString("bsc");

    public final StringPath bscPortId = createString("bscPortId");

    public final StringPath desiredMsc = createString("desiredMsc");

    public final StringPath dtype = createString("dtype");

    public final StringPath dynamicAbisScope = createString("dynamicAbisScope");

    public final BooleanPath dynamicAbisSupported = createBoolean("dynamicAbisSupported");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Long> gprsDlTrputKbps100 = createNumber("gprsDlTrputKbps100", Long.class);

    public final NumberPath<Long> gprsDlTrputKbps95 = createNumber("gprsDlTrputKbps95", Long.class);

    public final NumberPath<Long> gprsDlTrputKbps98 = createNumber("gprsDlTrputKbps98", Long.class);

    public final BooleanPath hasDownStreamNode = createBoolean("hasDownStreamNode");

    public final StringPath id = createString("id");

    public final NumberPath<Float> loadFactor4Dimensioning = createNumber("loadFactor4Dimensioning", Float.class);

    public final NumberPath<Float> loadfactor4overloadedalarms = createNumber("loadfactor4overloadedalarms", Float.class);

    public final BooleanPath lockChain4thisLeafBtsNB = createBoolean("lockChain4thisLeafBtsNB");

    public final BooleanPath lockedForSAoptimization = createBoolean("lockedForSAoptimization");

    public final NumberPath<Float> maxGprsDLTrput = createNumber("maxGprsDLTrput", Float.class);

    public final NumberPath<Float> maxGprsDLTrput4eachCell = createNumber("maxGprsDLTrput4eachCell", Float.class);

    public final NumberPath<Long> maxNbAssignedPdch4eachCellDownlink = createNumber("maxNbAssignedPdch4eachCellDownlink", Long.class);

    public final NumberPath<Long> maxNbAssignedPdchDownlink = createNumber("maxNbAssignedPdchDownlink", Long.class);

    public final NumberPath<Integer> maxNbAssignedPdchPerCellUplink = createNumber("maxNbAssignedPdchPerCellUplink", Integer.class);

    public final NumberPath<Integer> maxNbAssignedPdchUplink = createNumber("maxNbAssignedPdchUplink", Integer.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Float> maxNbErlangs4eachCell = createNumber("maxNbErlangs4eachCell", Float.class);

    public final NumberPath<Long> maxNbOutgoingPorts = createNumber("maxNbOutgoingPorts", Long.class);

    public final NumberPath<Long> maxNbTrx = createNumber("maxNbTrx", Long.class);

    public final NumberPath<Long> maxNbTrx4eachCell = createNumber("maxNbTrx4eachCell", Long.class);

    public final NumberPath<Float> maxULThroughput = createNumber("maxULThroughput", Float.class);

    public final NumberPath<Float> maxULThroughput4eachCell = createNumber("maxULThroughput4eachCell", Float.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbCsUsers = createNumber("nbCsUsers", Long.class);

    public final NumberPath<Long> nbCsUsers100 = createNumber("nbCsUsers100", Long.class);

    public final NumberPath<Long> nbCsUsers95 = createNumber("nbCsUsers95", Long.class);

    public final NumberPath<Long> nbCsUsers98 = createNumber("nbCsUsers98", Long.class);

    public final NumberPath<Long> nbDynamicAbisChan100 = createNumber("nbDynamicAbisChan100", Long.class);

    public final NumberPath<Long> nbDynamicAbisChan95 = createNumber("nbDynamicAbisChan95", Long.class);

    public final NumberPath<Long> nbDynamicAbisChan98 = createNumber("nbDynamicAbisChan98", Long.class);

    public final NumberPath<Long> nbExtraDynamicAbisChan100 = createNumber("nbExtraDynamicAbisChan100", Long.class);

    public final NumberPath<Long> nbExtraDynamicAbisChan95 = createNumber("nbExtraDynamicAbisChan95", Long.class);

    public final NumberPath<Long> nbExtraDynamicAbisChan98 = createNumber("nbExtraDynamicAbisChan98", Long.class);

    public final NumberPath<Integer> nbPcmChan4Bts = createNumber("nbPcmChan4Bts", Integer.class);

    public final NumberPath<Integer> nbPcmChanPerTrx = createNumber("nbPcmChanPerTrx", Integer.class);

    public final NumberPath<Long> nbSimActiveGprsUsers100 = createNumber("nbSimActiveGprsUsers100", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers95 = createNumber("nbSimActiveGprsUsers95", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers98 = createNumber("nbSimActiveGprsUsers98", Long.class);

    public final NumberPath<Long> nbSimActivePdch100 = createNumber("nbSimActivePdch100", Long.class);

    public final NumberPath<Long> nbSimActivePdch95 = createNumber("nbSimActivePdch95", Long.class);

    public final NumberPath<Long> nbSimActivePdch98 = createNumber("nbSimActivePdch98", Long.class);

    public final NumberPath<Long> nbTotalDynamicAbisChan100 = createNumber("nbTotalDynamicAbisChan100", Long.class);

    public final NumberPath<Long> nbTotalDynamicAbisChan95 = createNumber("nbTotalDynamicAbisChan95", Long.class);

    public final NumberPath<Long> nbTotalDynamicAbisChan98 = createNumber("nbTotalDynamicAbisChan98", Long.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath oldBsc = createString("oldBsc");

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> reqNbPcmChan4thisNodeBSFAlloc = createNumber("reqNbPcmChan4thisNodeBSFAlloc", Long.class);

    public final NumberPath<Long> reqNbPcmChan4thisNodeUsed = createNumber("reqNbPcmChan4thisNodeUsed", Long.class);

    public final StringPath site = createString("site");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = createEnum("transmissionArchitectureMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QBts(String variable) {
        super(Bts.class, forVariable(variable));
    }

    public QBts(Path<? extends Bts> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBts(PathMetadata metadata) {
        super(Bts.class, metadata);
    }

}

