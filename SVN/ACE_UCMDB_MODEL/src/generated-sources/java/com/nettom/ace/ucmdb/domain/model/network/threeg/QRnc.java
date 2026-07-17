package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRnc is a Querydsl query type for Rnc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRnc extends EntityPathBase<Rnc> {

    private static final long serialVersionUID = -1117659351L;

    public static final QRnc rnc = new QRnc("rnc");

    public final NumberPath<Long> abisOptimsationLevel = createNumber("abisOptimsationLevel", Long.class);

    public final NumberPath<Float> accessNetCsldtdCostAfterOpt = createNumber("accessNetCsldtdCostAfterOpt", Float.class);

    public final NumberPath<Float> accessNetCsldtdCostBeforeOpt = createNumber("accessNetCsldtdCostBeforeOpt", Float.class);

    public final NumberPath<Integer> availableChannelElementsDownlink = createNumber("availableChannelElementsDownlink", Integer.class);

    public final NumberPath<Integer> availableChannelElementsUplink = createNumber("availableChannelElementsUplink", Integer.class);

    public final NumberPath<Float> averageKbpsPerSubscriber = createNumber("averageKbpsPerSubscriber", Float.class);

    public final NumberPath<Float> avgNbErlangPerSub = createNumber("avgNbErlangPerSub", Float.class);

    public final NumberPath<Float> csDlTrputKbps100 = createNumber("csDlTrputKbps100", Float.class);

    public final NumberPath<Float> csDlTrputKbps95 = createNumber("csDlTrputKbps95", Float.class);

    public final NumberPath<Float> csDlTrputKbps98 = createNumber("csDlTrputKbps98", Float.class);

    public final NumberPath<Float> dlTrputKbps100 = createNumber("dlTrputKbps100", Float.class);

    public final NumberPath<Float> dlTrputKbps95 = createNumber("dlTrputKbps95", Float.class);

    public final NumberPath<Float> dlTrputKbps98 = createNumber("dlTrputKbps98", Float.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final NumberPath<Float> extraIuBandwithForIurTraffic = createNumber("extraIuBandwithForIurTraffic", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> iubTruputBeforeRncOpt = createNumber("iubTruputBeforeRncOpt", Float.class);

    public final NumberPath<Float> iuCsOverheadFactor = createNumber("iuCsOverheadFactor", Float.class);

    public final NumberPath<Float> iuCsReqTrputKbps = createNumber("iuCsReqTrputKbps", Float.class);

    public final NumberPath<Float> iuCsReqTrputKbpsBsAlloc = createNumber("iuCsReqTrputKbpsBsAlloc", Float.class);

    public final NumberPath<Float> iuOverheadFactor = createNumber("iuOverheadFactor", Float.class);

    public final NumberPath<Float> iuPsOverheadFactor = createNumber("iuPsOverheadFactor", Float.class);

    public final NumberPath<Float> iuPsReqTrputKbps = createNumber("iuPsReqTrputKbps", Float.class);

    public final NumberPath<Float> iuPsReqTrputKbpsBsAlloc = createNumber("iuPsReqTrputKbpsBsAlloc", Float.class);

    public final NumberPath<Float> iuReqTrputKbps = createNumber("iuReqTrputKbps", Float.class);

    public final NumberPath<Float> iuReqTrputKbpsBsAlloc = createNumber("iuReqTrputKbpsBsAlloc", Float.class);

    public final NumberPath<Float> leasedLineAvailability = createNumber("leasedLineAvailability", Float.class);

    public final NumberPath<Float> loadFactor4OverloadedAlarms = createNumber("loadFactor4OverloadedAlarms", Float.class);

    public final BooleanPath locked = createBoolean("locked");

    public final BooleanPath lockedForSAoptimization = createBoolean("lockedForSAoptimization");

    public final NumberPath<Long> maxAvailablePort4eachNodeBSite = createNumber("maxAvailablePort4eachNodeBSite", Long.class);

    public final NumberPath<Float> maxCsDLTrput = createNumber("maxCsDLTrput", Float.class);

    public final NumberPath<Float> maxCsULTrput = createNumber("maxCsULTrput", Float.class);

    public final NumberPath<Float> maxDLTrput = createNumber("maxDLTrput", Float.class);

    public final NumberPath<Long> maxDsLevelXLinks = createNumber("maxDsLevelXLinks", Long.class);

    public final NumberPath<Long> maxDsNodeB4eachNodeBSite = createNumber("maxDsNodeB4eachNodeBSite", Long.class);

    public final NumberPath<Float> maxIslLoad = createNumber("maxIslLoad", Float.class);

    public final NumberPath<Float> maxIubPerLicense = createNumber("maxIubPerLicense", Float.class);

    public final NumberPath<Float> maxIubTrput = createNumber("maxIubTrput", Float.class);

    public final NumberPath<Float> maxIubTrputPerES = createNumber("maxIubTrputPerES", Float.class);

    public final NumberPath<Float> maxIubTrputPerMS = createNumber("maxIubTrputPerMS", Float.class);

    public final NumberPath<Long> maxLevelXHops2NodeB = createNumber("maxLevelXHops2NodeB", Long.class);

    public final NumberPath<Long> maxLevelXLinks4eachNodeBSite = createNumber("maxLevelXLinks4eachNodeBSite", Long.class);

    public final NumberPath<Long> maxMajorChangeFromExistingTopo = createNumber("maxMajorChangeFromExistingTopo", Long.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Long> maxNbChanges4LAOpt = createNumber("maxNbChanges4LAOpt", Long.class);

    public final NumberPath<Long> maxNbChanges4RAOpt = createNumber("maxNbChanges4RAOpt", Long.class);

    public final NumberPath<Long> maxNbChanges4RncSAOpt = createNumber("maxNbChanges4RncSAOpt", Long.class);

    public final NumberPath<Long> maxNbChangesPerSubRack = createNumber("maxNbChangesPerSubRack", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers = createNumber("maxNbCsSubscribers", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Long> maxNbNodeb = createNumber("maxNbNodeb", Long.class);

    public final NumberPath<Long> maxNbNodeBInDropInsertChain = createNumber("maxNbNodeBInDropInsertChain", Long.class);

    public final NumberPath<Long> maxNbPsSubscribers = createNumber("maxNbPsSubscribers", Long.class);

    public final NumberPath<Float> maxNbSimUser = createNumber("maxNbSimUser", Float.class);

    public final NumberPath<Float> maxPagingCapacity = createNumber("maxPagingCapacity", Float.class);

    public final NumberPath<Float> maxPsDLTrput = createNumber("maxPsDLTrput", Float.class);

    public final NumberPath<Float> maxPsULTrput = createNumber("maxPsULTrput", Float.class);

    public final NumberPath<Float> maxTrputKbps = createNumber("maxTrputKbps", Float.class);

    public final NumberPath<Float> maxULTrput = createNumber("maxULTrput", Float.class);

    public final NumberPath<Float> microwaveAvailability = createNumber("microwaveAvailability", Float.class);

    public final NumberPath<Float> minReqAvailabilityOfNodeB = createNumber("minReqAvailabilityOfNodeB", Float.class);

    public final StringPath msc = createString("msc");

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbLicense = createNumber("nbLicense", Long.class);

    public final NumberPath<Long> nbSimCsUsers100 = createNumber("nbSimCsUsers100", Long.class);

    public final NumberPath<Long> nbSimCsUsers95 = createNumber("nbSimCsUsers95", Long.class);

    public final NumberPath<Long> nbSimCsUsers98 = createNumber("nbSimCsUsers98", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers100 = createNumber("nbSimHsdpaUsers100", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers95 = createNumber("nbSimHsdpaUsers95", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers98 = createNumber("nbSimHsdpaUsers98", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers100 = createNumber("nbSimUmtsPsUsers100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers95 = createNumber("nbSimUmtsPsUsers95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers98 = createNumber("nbSimUmtsPsUsers98", Long.class);

    public final NumberPath<Long> nbSimUsers100 = createNumber("nbSimUsers100", Long.class);

    public final NumberPath<Long> nbSimUsers95 = createNumber("nbSimUsers95", Long.class);

    public final NumberPath<Long> nbSimUsers98 = createNumber("nbSimUsers98", Long.class);

    public final NumberPath<Long> nbUsedCE100 = createNumber("nbUsedCE100", Long.class);

    public final NumberPath<Long> nbUsedCE95 = createNumber("nbUsedCE95", Long.class);

    public final NumberPath<Long> nbUsedCE98 = createNumber("nbUsedCE98", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.NodeB2RncOptStrategy> nodeB2RncOptStrategy = createEnum("nodeB2RncOptStrategy", com.nettom.ace.ucmdb.domain.model.UserTypes.NodeB2RncOptStrategy.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath operator = createString("operator");

    public final NumberPath<Long> optParamPopulationSize = createNumber("optParamPopulationSize", Long.class);

    public final NumberPath<Float> overloadThreshold4IslLoad = createNumber("overloadThreshold4IslLoad", Float.class);

    public final NumberPath<Float> overloadThreshold4IubTruput = createNumber("overloadThreshold4IubTruput", Float.class);

    public final BooleanPath permission2ChangeLoops = createBoolean("permission2ChangeLoops");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> psDlTrputKbps100 = createNumber("psDlTrputKbps100", Float.class);

    public final NumberPath<Float> psDlTrputKbps95 = createNumber("psDlTrputKbps95", Float.class);

    public final NumberPath<Float> psDlTrputKbps98 = createNumber("psDlTrputKbps98", Float.class);

    public final StringPath rncSaOptChangeSummary = createString("rncSaOptChangeSummary");

    public final StringPath sgsn = createString("sgsn");

    public final StringPath site = createString("site");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Float> trafficScaleFactor4Cells = createNumber("trafficScaleFactor4Cells", Float.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QRnc(String variable) {
        super(Rnc.class, forVariable(variable));
    }

    public QRnc(Path<? extends Rnc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRnc(PathMetadata metadata) {
        super(Rnc.class, metadata);
    }

}

