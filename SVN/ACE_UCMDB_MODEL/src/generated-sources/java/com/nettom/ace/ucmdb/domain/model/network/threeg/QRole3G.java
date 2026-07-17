package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole3G is a Querydsl query type for Role3G
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole3G extends EntityPathBase<Role3G> {

    private static final long serialVersionUID = -1601956696L;

    public static final QRole3G role3G = new QRole3G("role3G");

    public final QNodeB _super = new QNodeB(this);

    //inherited
    public final NumberPath<Long> af11BwPriority = _super.af11BwPriority;

    //inherited
    public final NumberPath<Long> af12BwPriority = _super.af12BwPriority;

    //inherited
    public final NumberPath<Integer> availableCesPerCellinDownLink = _super.availableCesPerCellinDownLink;

    //inherited
    public final NumberPath<Integer> availableCesPerCellinUpLink = _super.availableCesPerCellinUpLink;

    //inherited
    public final NumberPath<Long> beBwPriority = _super.beBwPriority;

    //inherited
    public final NumberPath<Float> csIubTrput100 = _super.csIubTrput100;

    //inherited
    public final NumberPath<Float> csIubTrput95 = _super.csIubTrput95;

    //inherited
    public final NumberPath<Float> csIubTrput98 = _super.csIubTrput98;

    //inherited
    public final NumberPath<Float> csIubTrputAvg = _super.csIubTrputAvg;

    //inherited
    public final NumberPath<Float> csIubTrputKbps = _super.csIubTrputKbps;

    //inherited
    public final NumberPath<Float> csIubTrputMin = _super.csIubTrputMin;

    //inherited
    public final NumberPath<Float> csIubTrputStd = _super.csIubTrputStd;

    //inherited
    public final StringPath desiredMsc = _super.desiredMsc;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = _super.ethVCMapping;

    //inherited
    public final BooleanPath hasDownStreamNode = _super.hasDownStreamNode;

    //inherited
    public final NumberPath<Float> hsdpaIubTrput100 = _super.hsdpaIubTrput100;

    //inherited
    public final NumberPath<Float> hsdpaIubTrput95 = _super.hsdpaIubTrput95;

    //inherited
    public final NumberPath<Float> hsdpaIubTrput98 = _super.hsdpaIubTrput98;

    //inherited
    public final NumberPath<Float> hsdpaIubTrputKbps = _super.hsdpaIubTrputKbps;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Float> iubOverheadFactor = _super.iubOverheadFactor;

    //inherited
    public final NumberPath<Float> iubTrputForNodeB2RncOpt = _super.iubTrputForNodeB2RncOpt;

    //inherited
    public final StringPath lac = _super.lac;

    //inherited
    public final NumberPath<Float> loadFactor4Dimensioning = _super.loadFactor4Dimensioning;

    //inherited
    public final NumberPath<Float> loadFactor4OverloadedAlarms = _super.loadFactor4OverloadedAlarms;

    //inherited
    public final BooleanPath lockChain4ThisLeafBtsNodeB = _super.lockChain4ThisLeafBtsNodeB;

    //inherited
    public final BooleanPath lockedForNodebToRncOpt = _super.lockedForNodebToRncOpt;

    //inherited
    public final BooleanPath lockedForSAoptimization = _super.lockedForSAoptimization;

    //inherited
    public final NumberPath<Integer> maxAvailableChannelDownlink = _super.maxAvailableChannelDownlink;

    //inherited
    public final NumberPath<Integer> maxAvailableChannelUplink = _super.maxAvailableChannelUplink;

    //inherited
    public final NumberPath<Float> maxCsDLTrput = _super.maxCsDLTrput;

    //inherited
    public final NumberPath<Float> maxCsULTrput = _super.maxCsULTrput;

    //inherited
    public final NumberPath<Float> maxDLTrput = _super.maxDLTrput;

    //inherited
    public final NumberPath<Float> maxHsdpaTrput100 = _super.maxHsdpaTrput100;

    //inherited
    public final NumberPath<Float> maxHsdpaTrput95 = _super.maxHsdpaTrput95;

    //inherited
    public final NumberPath<Float> maxHsdpaTrput98 = _super.maxHsdpaTrput98;

    //inherited
    public final NumberPath<Float> maxHsdpaTrputKbps = _super.maxHsdpaTrputKbps;

    //inherited
    public final NumberPath<Long> maxNbCells = _super.maxNbCells;

    //inherited
    public final NumberPath<Integer> maxNbCsUsersSupp = _super.maxNbCsUsersSupp;

    //inherited
    public final NumberPath<Float> maxNbErlangs = _super.maxNbErlangs;

    //inherited
    public final NumberPath<Integer> maxNbPsUsersSupp = _super.maxNbPsUsersSupp;

    //inherited
    public final NumberPath<Float> maxPsDLTrput = _super.maxPsDLTrput;

    //inherited
    public final NumberPath<Float> maxPsULTrput = _super.maxPsULTrput;

    //inherited
    public final NumberPath<Float> maxRtwpPerCell = _super.maxRtwpPerCell;

    //inherited
    public final NumberPath<Float> maxTransmitPower = _super.maxTransmitPower;

    //inherited
    public final NumberPath<Float> maxTransmitPowerPerCell = _super.maxTransmitPowerPerCell;

    //inherited
    public final NumberPath<Float> maxULTrput = _super.maxULTrput;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final NumberPath<Long> nbAllocCE = _super.nbAllocCE;

    //inherited
    public final NumberPath<Long> nbAllocHsdpaCE = _super.nbAllocHsdpaCE;

    //inherited
    public final NumberPath<Long> nbAllocHsdpaCodes = _super.nbAllocHsdpaCodes;

    //inherited
    public final NumberPath<Long> nbAllocUmtsCE = _super.nbAllocUmtsCE;

    //inherited
    public final NumberPath<Float> nbErlangsAvg = _super.nbErlangsAvg;

    //inherited
    public final NumberPath<Integer> nbLanPort = _super.nbLanPort;

    //inherited
    public final NumberPath<Long> nbSimActiveCE100 = _super.nbSimActiveCE100;

    //inherited
    public final NumberPath<Long> nbSimActiveCE95 = _super.nbSimActiveCE95;

    //inherited
    public final NumberPath<Long> nbSimActiveCE98 = _super.nbSimActiveCE98;

    //inherited
    public final NumberPath<Long> nbSimActiveCEAvg = _super.nbSimActiveCEAvg;

    //inherited
    public final NumberPath<Long> nbSimActiveCEMin = _super.nbSimActiveCEMin;

    //inherited
    public final NumberPath<Long> nbSimActiveCEStd = _super.nbSimActiveCEStd;

    //inherited
    public final NumberPath<Long> nbSimActiveHsdpaCodes100 = _super.nbSimActiveHsdpaCodes100;

    //inherited
    public final NumberPath<Long> nbSimActiveHsdpaCodes95 = _super.nbSimActiveHsdpaCodes95;

    //inherited
    public final NumberPath<Long> nbSimActiveHsdpaCodes98 = _super.nbSimActiveHsdpaCodes98;

    //inherited
    public final NumberPath<Long> nbSimCsUsers100 = _super.nbSimCsUsers100;

    //inherited
    public final NumberPath<Long> nbSimCsUsers95 = _super.nbSimCsUsers95;

    //inherited
    public final NumberPath<Long> nbSimCsUsers98 = _super.nbSimCsUsers98;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCE100 = _super.nbSimHsdpaPsCE100;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCE95 = _super.nbSimHsdpaPsCE95;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCE98 = _super.nbSimHsdpaPsCE98;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCEAvg = _super.nbSimHsdpaPsCEAvg;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCEMin = _super.nbSimHsdpaPsCEMin;

    //inherited
    public final NumberPath<Long> nbSimHsdpaPsCEStd = _super.nbSimHsdpaPsCEStd;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers100 = _super.nbSimHsdpaUsers100;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers95 = _super.nbSimHsdpaUsers95;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers98 = _super.nbSimHsdpaUsers98;

    //inherited
    public final NumberPath<Long> nbSimPsCE100 = _super.nbSimPsCE100;

    //inherited
    public final NumberPath<Long> nbSimPsCE95 = _super.nbSimPsCE95;

    //inherited
    public final NumberPath<Long> nbSimPsCE98 = _super.nbSimPsCE98;

    //inherited
    public final NumberPath<Long> nbSimPsCEAvg = _super.nbSimPsCEAvg;

    //inherited
    public final NumberPath<Long> nbSimPsCEMin = _super.nbSimPsCEMin;

    //inherited
    public final NumberPath<Long> nbSimPsCEStd = _super.nbSimPsCEStd;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCE100 = _super.nbSimUmtsCsCE100;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCE95 = _super.nbSimUmtsCsCE95;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCE98 = _super.nbSimUmtsCsCE98;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCEAvg = _super.nbSimUmtsCsCEAvg;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCEMin = _super.nbSimUmtsCsCEMin;

    //inherited
    public final NumberPath<Long> nbSimUmtsCsCEStd = _super.nbSimUmtsCsCEStd;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCE100 = _super.nbSimUmtsPsCE100;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCE95 = _super.nbSimUmtsPsCE95;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCE98 = _super.nbSimUmtsPsCE98;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCEAvg = _super.nbSimUmtsPsCEAvg;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCEMin = _super.nbSimUmtsPsCEMin;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsCEStd = _super.nbSimUmtsPsCEStd;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers100 = _super.nbSimUmtsPsUsers100;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers95 = _super.nbSimUmtsPsUsers95;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers98 = _super.nbSimUmtsPsUsers98;

    //inherited
    public final NumberPath<Long> nbSimUsers100 = _super.nbSimUsers100;

    //inherited
    public final NumberPath<Long> nbSimUsers95 = _super.nbSimUsers95;

    //inherited
    public final NumberPath<Long> nbSimUsers98 = _super.nbSimUsers98;

    //inherited
    public final NumberPath<Long> nextCellCount = _super.nextCellCount;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath oldRnc = _super.oldRnc;

    //inherited
    public final StringPath oldRncSubrack = _super.oldRncSubrack;

    //inherited
    public final StringPath operator = _super.operator;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Float> psIubTrput100 = _super.psIubTrput100;

    //inherited
    public final NumberPath<Float> psIubTrput95 = _super.psIubTrput95;

    //inherited
    public final NumberPath<Float> psIubTrput98 = _super.psIubTrput98;

    //inherited
    public final NumberPath<Float> psIubTrputAvg = _super.psIubTrputAvg;

    //inherited
    public final NumberPath<Float> psIubTrputKbps = _super.psIubTrputKbps;

    //inherited
    public final NumberPath<Float> psIubTrputMin = _super.psIubTrputMin;

    //inherited
    public final NumberPath<Float> psIubTrputStd = _super.psIubTrputStd;

    //inherited
    public final StringPath r99HsdpaCEAlloc = _super.r99HsdpaCEAlloc;

    //inherited
    public final StringPath rac = _super.rac;

    //inherited
    public final NumberPath<Float> reqIubTrputKbpsSim = _super.reqIubTrputKbpsSim;

    //inherited
    public final NumberPath<Float> reqTotalTrputKbps = _super.reqTotalTrputKbps;

    //inherited
    public final NumberPath<Float> reqTrputKbps = _super.reqTrputKbps;

    //inherited
    public final NumberPath<Float> reqTrputKbps4ThisNodeBSFAlloc = _super.reqTrputKbps4ThisNodeBSFAlloc;

    //inherited
    public final NumberPath<Float> reqTrputKbpsDS = _super.reqTrputKbpsDS;

    //inherited
    public final NumberPath<Float> reqTrputKbpsUS = _super.reqTrputKbpsUS;

    //inherited
    public final NumberPath<Float> reqTrputKbpsUsed = _super.reqTrputKbpsUsed;

    //inherited
    public final StringPath rnc = _super.rnc;

    //inherited
    public final StringPath rncSubrack = _super.rncSubrack;

    public final StringPath roleContainer = createString("roleContainer");

    //inherited
    public final BooleanPath separateAllocCE = _super.separateAllocCE;

    //inherited
    public final NumberPath<Float> signalingBandwidthKbps = _super.signalingBandwidthKbps;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final NumberPath<Float> softerHandover = _super.softerHandover;

    //inherited
    public final NumberPath<Float> softHandover = _super.softHandover;

    //inherited
    public final NumberPath<Float> totalIubTrput100 = _super.totalIubTrput100;

    //inherited
    public final NumberPath<Float> totalIubTrput95 = _super.totalIubTrput95;

    //inherited
    public final NumberPath<Float> totalIubTrput98 = _super.totalIubTrput98;

    //inherited
    public final NumberPath<Float> totalIubTrputAvg = _super.totalIubTrputAvg;

    //inherited
    public final NumberPath<Float> totalIubTrputMin = _super.totalIubTrputMin;

    //inherited
    public final NumberPath<Float> totalIubTrputStd = _super.totalIubTrputStd;

    //inherited
    public final NumberPath<Float> trafficKbpsAverage = _super.trafficKbpsAverage;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = _super.transmissionArchitectureMode;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public QRole3G(String variable) {
        super(Role3G.class, forVariable(variable));
    }

    public QRole3G(Path<? extends Role3G> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole3G(PathMetadata metadata) {
        super(Role3G.class, metadata);
    }

}

