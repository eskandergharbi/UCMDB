package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeB is a Querydsl query type for NodeB
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeB extends EntityPathBase<NodeB> {

    private static final long serialVersionUID = -332472446L;

    public static final QNodeB nodeB = new QNodeB("nodeB");

    public final NumberPath<Long> af11BwPriority = createNumber("af11BwPriority", Long.class);

    public final NumberPath<Long> af12BwPriority = createNumber("af12BwPriority", Long.class);

    public final NumberPath<Integer> availableCesPerCellinDownLink = createNumber("availableCesPerCellinDownLink", Integer.class);

    public final NumberPath<Integer> availableCesPerCellinUpLink = createNumber("availableCesPerCellinUpLink", Integer.class);

    public final NumberPath<Long> beBwPriority = createNumber("beBwPriority", Long.class);

    public final NumberPath<Float> csIubTrput100 = createNumber("csIubTrput100", Float.class);

    public final NumberPath<Float> csIubTrput95 = createNumber("csIubTrput95", Float.class);

    public final NumberPath<Float> csIubTrput98 = createNumber("csIubTrput98", Float.class);

    public final NumberPath<Float> csIubTrputAvg = createNumber("csIubTrputAvg", Float.class);

    public final NumberPath<Float> csIubTrputKbps = createNumber("csIubTrputKbps", Float.class);

    public final NumberPath<Float> csIubTrputMin = createNumber("csIubTrputMin", Float.class);

    public final NumberPath<Float> csIubTrputStd = createNumber("csIubTrputStd", Float.class);

    public final StringPath desiredMsc = createString("desiredMsc");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final BooleanPath hasDownStreamNode = createBoolean("hasDownStreamNode");

    public final NumberPath<Float> hsdpaIubTrput100 = createNumber("hsdpaIubTrput100", Float.class);

    public final NumberPath<Float> hsdpaIubTrput95 = createNumber("hsdpaIubTrput95", Float.class);

    public final NumberPath<Float> hsdpaIubTrput98 = createNumber("hsdpaIubTrput98", Float.class);

    public final NumberPath<Float> hsdpaIubTrputKbps = createNumber("hsdpaIubTrputKbps", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> iubOverheadFactor = createNumber("iubOverheadFactor", Float.class);

    public final NumberPath<Float> iubTrputForNodeB2RncOpt = createNumber("iubTrputForNodeB2RncOpt", Float.class);

    public final StringPath lac = createString("lac");

    public final NumberPath<Float> loadFactor4Dimensioning = createNumber("loadFactor4Dimensioning", Float.class);

    public final NumberPath<Float> loadFactor4OverloadedAlarms = createNumber("loadFactor4OverloadedAlarms", Float.class);

    public final BooleanPath lockChain4ThisLeafBtsNodeB = createBoolean("lockChain4ThisLeafBtsNodeB");

    public final BooleanPath lockedForNodebToRncOpt = createBoolean("lockedForNodebToRncOpt");

    public final BooleanPath lockedForSAoptimization = createBoolean("lockedForSAoptimization");

    public final NumberPath<Integer> maxAvailableChannelDownlink = createNumber("maxAvailableChannelDownlink", Integer.class);

    public final NumberPath<Integer> maxAvailableChannelUplink = createNumber("maxAvailableChannelUplink", Integer.class);

    public final NumberPath<Float> maxCsDLTrput = createNumber("maxCsDLTrput", Float.class);

    public final NumberPath<Float> maxCsULTrput = createNumber("maxCsULTrput", Float.class);

    public final NumberPath<Float> maxDLTrput = createNumber("maxDLTrput", Float.class);

    public final NumberPath<Float> maxHsdpaTrput100 = createNumber("maxHsdpaTrput100", Float.class);

    public final NumberPath<Float> maxHsdpaTrput95 = createNumber("maxHsdpaTrput95", Float.class);

    public final NumberPath<Float> maxHsdpaTrput98 = createNumber("maxHsdpaTrput98", Float.class);

    public final NumberPath<Float> maxHsdpaTrputKbps = createNumber("maxHsdpaTrputKbps", Float.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Integer> maxNbCsUsersSupp = createNumber("maxNbCsUsersSupp", Integer.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Integer> maxNbPsUsersSupp = createNumber("maxNbPsUsersSupp", Integer.class);

    public final NumberPath<Float> maxPsDLTrput = createNumber("maxPsDLTrput", Float.class);

    public final NumberPath<Float> maxPsULTrput = createNumber("maxPsULTrput", Float.class);

    public final NumberPath<Float> maxRtwpPerCell = createNumber("maxRtwpPerCell", Float.class);

    public final NumberPath<Float> maxTransmitPower = createNumber("maxTransmitPower", Float.class);

    public final NumberPath<Float> maxTransmitPowerPerCell = createNumber("maxTransmitPowerPerCell", Float.class);

    public final NumberPath<Float> maxULTrput = createNumber("maxULTrput", Float.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbAllocCE = createNumber("nbAllocCE", Long.class);

    public final NumberPath<Long> nbAllocHsdpaCE = createNumber("nbAllocHsdpaCE", Long.class);

    public final NumberPath<Long> nbAllocHsdpaCodes = createNumber("nbAllocHsdpaCodes", Long.class);

    public final NumberPath<Long> nbAllocUmtsCE = createNumber("nbAllocUmtsCE", Long.class);

    public final NumberPath<Float> nbErlangsAvg = createNumber("nbErlangsAvg", Float.class);

    public final NumberPath<Integer> nbLanPort = createNumber("nbLanPort", Integer.class);

    public final NumberPath<Long> nbSimActiveCE100 = createNumber("nbSimActiveCE100", Long.class);

    public final NumberPath<Long> nbSimActiveCE95 = createNumber("nbSimActiveCE95", Long.class);

    public final NumberPath<Long> nbSimActiveCE98 = createNumber("nbSimActiveCE98", Long.class);

    public final NumberPath<Long> nbSimActiveCEAvg = createNumber("nbSimActiveCEAvg", Long.class);

    public final NumberPath<Long> nbSimActiveCEMin = createNumber("nbSimActiveCEMin", Long.class);

    public final NumberPath<Long> nbSimActiveCEStd = createNumber("nbSimActiveCEStd", Long.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes100 = createNumber("nbSimActiveHsdpaCodes100", Long.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes95 = createNumber("nbSimActiveHsdpaCodes95", Long.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes98 = createNumber("nbSimActiveHsdpaCodes98", Long.class);

    public final NumberPath<Long> nbSimCsUsers100 = createNumber("nbSimCsUsers100", Long.class);

    public final NumberPath<Long> nbSimCsUsers95 = createNumber("nbSimCsUsers95", Long.class);

    public final NumberPath<Long> nbSimCsUsers98 = createNumber("nbSimCsUsers98", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCE100 = createNumber("nbSimHsdpaPsCE100", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCE95 = createNumber("nbSimHsdpaPsCE95", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCE98 = createNumber("nbSimHsdpaPsCE98", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCEAvg = createNumber("nbSimHsdpaPsCEAvg", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCEMin = createNumber("nbSimHsdpaPsCEMin", Long.class);

    public final NumberPath<Long> nbSimHsdpaPsCEStd = createNumber("nbSimHsdpaPsCEStd", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers100 = createNumber("nbSimHsdpaUsers100", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers95 = createNumber("nbSimHsdpaUsers95", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers98 = createNumber("nbSimHsdpaUsers98", Long.class);

    public final NumberPath<Long> nbSimPsCE100 = createNumber("nbSimPsCE100", Long.class);

    public final NumberPath<Long> nbSimPsCE95 = createNumber("nbSimPsCE95", Long.class);

    public final NumberPath<Long> nbSimPsCE98 = createNumber("nbSimPsCE98", Long.class);

    public final NumberPath<Long> nbSimPsCEAvg = createNumber("nbSimPsCEAvg", Long.class);

    public final NumberPath<Long> nbSimPsCEMin = createNumber("nbSimPsCEMin", Long.class);

    public final NumberPath<Long> nbSimPsCEStd = createNumber("nbSimPsCEStd", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCE100 = createNumber("nbSimUmtsCsCE100", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCE95 = createNumber("nbSimUmtsCsCE95", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCE98 = createNumber("nbSimUmtsCsCE98", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCEAvg = createNumber("nbSimUmtsCsCEAvg", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCEMin = createNumber("nbSimUmtsCsCEMin", Long.class);

    public final NumberPath<Long> nbSimUmtsCsCEStd = createNumber("nbSimUmtsCsCEStd", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCE100 = createNumber("nbSimUmtsPsCE100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCE95 = createNumber("nbSimUmtsPsCE95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCE98 = createNumber("nbSimUmtsPsCE98", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCEAvg = createNumber("nbSimUmtsPsCEAvg", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCEMin = createNumber("nbSimUmtsPsCEMin", Long.class);

    public final NumberPath<Long> nbSimUmtsPsCEStd = createNumber("nbSimUmtsPsCEStd", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers100 = createNumber("nbSimUmtsPsUsers100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers95 = createNumber("nbSimUmtsPsUsers95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers98 = createNumber("nbSimUmtsPsUsers98", Long.class);

    public final NumberPath<Long> nbSimUsers100 = createNumber("nbSimUsers100", Long.class);

    public final NumberPath<Long> nbSimUsers95 = createNumber("nbSimUsers95", Long.class);

    public final NumberPath<Long> nbSimUsers98 = createNumber("nbSimUsers98", Long.class);

    public final NumberPath<Long> nextCellCount = createNumber("nextCellCount", Long.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath oldRnc = createString("oldRnc");

    public final StringPath oldRncSubrack = createString("oldRncSubrack");

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> psIubTrput100 = createNumber("psIubTrput100", Float.class);

    public final NumberPath<Float> psIubTrput95 = createNumber("psIubTrput95", Float.class);

    public final NumberPath<Float> psIubTrput98 = createNumber("psIubTrput98", Float.class);

    public final NumberPath<Float> psIubTrputAvg = createNumber("psIubTrputAvg", Float.class);

    public final NumberPath<Float> psIubTrputKbps = createNumber("psIubTrputKbps", Float.class);

    public final NumberPath<Float> psIubTrputMin = createNumber("psIubTrputMin", Float.class);

    public final NumberPath<Float> psIubTrputStd = createNumber("psIubTrputStd", Float.class);

    public final StringPath r99HsdpaCEAlloc = createString("r99HsdpaCEAlloc");

    public final StringPath rac = createString("rac");

    public final NumberPath<Float> reqIubTrputKbpsSim = createNumber("reqIubTrputKbpsSim", Float.class);

    public final NumberPath<Float> reqTotalTrputKbps = createNumber("reqTotalTrputKbps", Float.class);

    public final NumberPath<Float> reqTrputKbps = createNumber("reqTrputKbps", Float.class);

    public final NumberPath<Float> reqTrputKbps4ThisNodeBSFAlloc = createNumber("reqTrputKbps4ThisNodeBSFAlloc", Float.class);

    public final NumberPath<Float> reqTrputKbpsDS = createNumber("reqTrputKbpsDS", Float.class);

    public final NumberPath<Float> reqTrputKbpsUS = createNumber("reqTrputKbpsUS", Float.class);

    public final NumberPath<Float> reqTrputKbpsUsed = createNumber("reqTrputKbpsUsed", Float.class);

    public final StringPath rnc = createString("rnc");

    public final StringPath rncSubrack = createString("rncSubrack");

    public final BooleanPath separateAllocCE = createBoolean("separateAllocCE");

    public final NumberPath<Float> signalingBandwidthKbps = createNumber("signalingBandwidthKbps", Float.class);

    public final StringPath site = createString("site");

    public final NumberPath<Float> softerHandover = createNumber("softerHandover", Float.class);

    public final NumberPath<Float> softHandover = createNumber("softHandover", Float.class);

    public final NumberPath<Float> totalIubTrput100 = createNumber("totalIubTrput100", Float.class);

    public final NumberPath<Float> totalIubTrput95 = createNumber("totalIubTrput95", Float.class);

    public final NumberPath<Float> totalIubTrput98 = createNumber("totalIubTrput98", Float.class);

    public final NumberPath<Float> totalIubTrputAvg = createNumber("totalIubTrputAvg", Float.class);

    public final NumberPath<Float> totalIubTrputMin = createNumber("totalIubTrputMin", Float.class);

    public final NumberPath<Float> totalIubTrputStd = createNumber("totalIubTrputStd", Float.class);

    public final NumberPath<Float> trafficKbpsAverage = createNumber("trafficKbpsAverage", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture> transmissionArchitectureMode = createEnum("transmissionArchitectureMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> vlanId = createNumber("vlanId", Long.class);

    public QNodeB(String variable) {
        super(NodeB.class, forVariable(variable));
    }

    public QNodeB(Path<? extends NodeB> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeB(PathMetadata metadata) {
        super(NodeB.class, metadata);
    }

}

