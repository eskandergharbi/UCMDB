package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole2G is a Querydsl query type for Role2G
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole2G extends EntityPathBase<Role2G> {

    private static final long serialVersionUID = 802972031L;

    public static final QRole2G role2G = new QRole2G("role2G");

    public final QBts _super = new QBts(this);

    //inherited
    public final StringPath bsc = _super.bsc;

    //inherited
    public final StringPath bscPortId = _super.bscPortId;

    //inherited
    public final StringPath desiredMsc = _super.desiredMsc;

    //inherited
    public final StringPath dtype = _super.dtype;

    //inherited
    public final StringPath dynamicAbisScope = _super.dynamicAbisScope;

    //inherited
    public final BooleanPath dynamicAbisSupported = _super.dynamicAbisSupported;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final NumberPath<Long> gprsDlTrputKbps100 = _super.gprsDlTrputKbps100;

    //inherited
    public final NumberPath<Long> gprsDlTrputKbps95 = _super.gprsDlTrputKbps95;

    //inherited
    public final NumberPath<Long> gprsDlTrputKbps98 = _super.gprsDlTrputKbps98;

    //inherited
    public final BooleanPath hasDownStreamNode = _super.hasDownStreamNode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Float> loadFactor4Dimensioning = _super.loadFactor4Dimensioning;

    //inherited
    public final NumberPath<Float> loadfactor4overloadedalarms = _super.loadfactor4overloadedalarms;

    //inherited
    public final BooleanPath lockChain4thisLeafBtsNB = _super.lockChain4thisLeafBtsNB;

    //inherited
    public final BooleanPath lockedForSAoptimization = _super.lockedForSAoptimization;

    //inherited
    public final NumberPath<Float> maxGprsDLTrput = _super.maxGprsDLTrput;

    //inherited
    public final NumberPath<Float> maxGprsDLTrput4eachCell = _super.maxGprsDLTrput4eachCell;

    //inherited
    public final NumberPath<Long> maxNbAssignedPdch4eachCellDownlink = _super.maxNbAssignedPdch4eachCellDownlink;

    //inherited
    public final NumberPath<Long> maxNbAssignedPdchDownlink = _super.maxNbAssignedPdchDownlink;

    //inherited
    public final NumberPath<Integer> maxNbAssignedPdchPerCellUplink = _super.maxNbAssignedPdchPerCellUplink;

    //inherited
    public final NumberPath<Integer> maxNbAssignedPdchUplink = _super.maxNbAssignedPdchUplink;

    //inherited
    public final NumberPath<Long> maxNbCells = _super.maxNbCells;

    //inherited
    public final NumberPath<Float> maxNbErlangs = _super.maxNbErlangs;

    //inherited
    public final NumberPath<Float> maxNbErlangs4eachCell = _super.maxNbErlangs4eachCell;

    //inherited
    public final NumberPath<Long> maxNbOutgoingPorts = _super.maxNbOutgoingPorts;

    //inherited
    public final NumberPath<Long> maxNbTrx = _super.maxNbTrx;

    //inherited
    public final NumberPath<Long> maxNbTrx4eachCell = _super.maxNbTrx4eachCell;

    //inherited
    public final NumberPath<Float> maxULThroughput = _super.maxULThroughput;

    //inherited
    public final NumberPath<Float> maxULThroughput4eachCell = _super.maxULThroughput4eachCell;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final NumberPath<Long> nbCsUsers = _super.nbCsUsers;

    //inherited
    public final NumberPath<Long> nbCsUsers100 = _super.nbCsUsers100;

    //inherited
    public final NumberPath<Long> nbCsUsers95 = _super.nbCsUsers95;

    //inherited
    public final NumberPath<Long> nbCsUsers98 = _super.nbCsUsers98;

    //inherited
    public final NumberPath<Long> nbDynamicAbisChan100 = _super.nbDynamicAbisChan100;

    //inherited
    public final NumberPath<Long> nbDynamicAbisChan95 = _super.nbDynamicAbisChan95;

    //inherited
    public final NumberPath<Long> nbDynamicAbisChan98 = _super.nbDynamicAbisChan98;

    //inherited
    public final NumberPath<Long> nbExtraDynamicAbisChan100 = _super.nbExtraDynamicAbisChan100;

    //inherited
    public final NumberPath<Long> nbExtraDynamicAbisChan95 = _super.nbExtraDynamicAbisChan95;

    //inherited
    public final NumberPath<Long> nbExtraDynamicAbisChan98 = _super.nbExtraDynamicAbisChan98;

    //inherited
    public final NumberPath<Integer> nbPcmChan4Bts = _super.nbPcmChan4Bts;

    //inherited
    public final NumberPath<Integer> nbPcmChanPerTrx = _super.nbPcmChanPerTrx;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers100 = _super.nbSimActiveGprsUsers100;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers95 = _super.nbSimActiveGprsUsers95;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers98 = _super.nbSimActiveGprsUsers98;

    //inherited
    public final NumberPath<Long> nbSimActivePdch100 = _super.nbSimActivePdch100;

    //inherited
    public final NumberPath<Long> nbSimActivePdch95 = _super.nbSimActivePdch95;

    //inherited
    public final NumberPath<Long> nbSimActivePdch98 = _super.nbSimActivePdch98;

    //inherited
    public final NumberPath<Long> nbTotalDynamicAbisChan100 = _super.nbTotalDynamicAbisChan100;

    //inherited
    public final NumberPath<Long> nbTotalDynamicAbisChan95 = _super.nbTotalDynamicAbisChan95;

    //inherited
    public final NumberPath<Long> nbTotalDynamicAbisChan98 = _super.nbTotalDynamicAbisChan98;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath oldBsc = _super.oldBsc;

    //inherited
    public final StringPath operator = _super.operator;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Long> reqNbPcmChan4thisNodeBSFAlloc = _super.reqNbPcmChan4thisNodeBSFAlloc;

    //inherited
    public final NumberPath<Long> reqNbPcmChan4thisNodeUsed = _super.reqNbPcmChan4thisNodeUsed;

    public final StringPath roleContainer = createString("roleContainer");

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = _super.transmissionArchitectureMode;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QRole2G(String variable) {
        super(Role2G.class, forVariable(variable));
    }

    public QRole2G(Path<? extends Role2G> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole2G(PathMetadata metadata) {
        super(Role2G.class, metadata);
    }

}

