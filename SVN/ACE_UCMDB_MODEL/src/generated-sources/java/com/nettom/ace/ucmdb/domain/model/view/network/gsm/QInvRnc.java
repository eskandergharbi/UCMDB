package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRnc is a Querydsl query type for InvRnc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRnc extends EntityPathBase<InvRnc> {

    private static final long serialVersionUID = 1797697765L;

    public static final QInvRnc invRnc = new QInvRnc("invRnc");

    public final NumberPath<Long> abisOptimsationLevel = createNumber("abisOptimsationLevel", Long.class);

    public final NumberPath<Float> accessNetCsldtdCostAfterOpt = createNumber("accessNetCsldtdCostAfterOpt", Float.class);

    public final NumberPath<Float> accessNetCsldtdCostBeforeOpt = createNumber("accessNetCsldtdCostBeforeOpt", Float.class);

    public final NumberPath<Double> availableChanelEmentsDownLink = createNumber("availableChanelEmentsDownLink", Double.class);

    public final NumberPath<Double> availableChanelEmentSupLink = createNumber("availableChanelEmentSupLink", Double.class);

    public final NumberPath<Float> averageKbpsPerSubscriber = createNumber("averageKbpsPerSubscriber", Float.class);

    public final NumberPath<Float> avgNberLangPerSub = createNumber("avgNberLangPerSub", Float.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final NumberPath<Float> csDlTrputKbps100 = createNumber("csDlTrputKbps100", Float.class);

    public final NumberPath<Float> csDlTrputKbps95 = createNumber("csDlTrputKbps95", Float.class);

    public final NumberPath<Float> csDlTrputKbps98 = createNumber("csDlTrputKbps98", Float.class);

    public final NumberPath<Float> dlTrputKbps100 = createNumber("dlTrputKbps100", Float.class);

    public final NumberPath<Float> dlTrputKbps95 = createNumber("dlTrputKbps95", Float.class);

    public final NumberPath<Float> dlTrputKbps98 = createNumber("dlTrputKbps98", Float.class);

    public final StringPath dType = createString("dType");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final NumberPath<Float> extraIuBandwithForIurTraffic = createNumber("extraIuBandwithForIurTraffic", Float.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final BooleanPath isLocked = createBoolean("isLocked");

    public final BooleanPath isLockedForSAoptimization = createBoolean("isLockedForSAoptimization");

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

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxAvailablePort4eachNodeBSite = createNumber("maxAvailablePort4eachNodeBSite", Long.class);

    public final NumberPath<Double> maxCsDLTrput = createNumber("maxCsDLTrput", Double.class);

    public final NumberPath<Double> maxCsULTrput = createNumber("maxCsULTrput", Double.class);

    public final NumberPath<Double> maxDLTrput = createNumber("maxDLTrput", Double.class);

    public final NumberPath<Long> maxDsLevelXLinks = createNumber("maxDsLevelXLinks", Long.class);

    public final NumberPath<Long> maxDsNodeB4eachNodeBSite = createNumber("maxDsNodeB4eachNodeBSite", Long.class);

    public final NumberPath<Float> maxIslLoad = createNumber("maxIslLoad", Float.class);

    public final NumberPath<Double> maxIubPerLicense = createNumber("maxIubPerLicense", Double.class);

    public final NumberPath<Float> maxIubTrput = createNumber("maxIubTrput", Float.class);

    public final NumberPath<Double> maxIubTrputPerES = createNumber("maxIubTrputPerES", Double.class);

    public final NumberPath<Double> maxIubTrputPerMS = createNumber("maxIubTrputPerMS", Double.class);

    public final NumberPath<Long> maxLevelXHops2NodeB = createNumber("maxLevelXHops2NodeB", Long.class);

    public final NumberPath<Long> maxLevelXLinks4eachNodeBSite = createNumber("maxLevelXLinks4eachNodeBSite", Long.class);

    public final NumberPath<Long> maxMajorChangeFromExistingTopo = createNumber("maxMajorChangeFromExistingTopo", Long.class);

    public final NumberPath<Double> maxNbCells = createNumber("maxNbCells", Double.class);

    public final NumberPath<Long> maxNbChanges4LAOpt = createNumber("maxNbChanges4LAOpt", Long.class);

    public final NumberPath<Long> maxNbChanges4RAOpt = createNumber("maxNbChanges4RAOpt", Long.class);

    public final NumberPath<Long> maxNbChanges4RncSAOpt = createNumber("maxNbChanges4RncSAOpt", Long.class);

    public final NumberPath<Long> maxNbChangesPerSubRack = createNumber("maxNbChangesPerSubRack", Long.class);

    public final NumberPath<Long> maxNbCsSubscribers = createNumber("maxNbCsSubscribers", Long.class);

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> maxNbNodeb = createNumber("maxNbNodeb", Double.class);

    public final NumberPath<Long> maxNbNodeBInDropInsertChain = createNumber("maxNbNodeBInDropInsertChain", Long.class);

    public final NumberPath<Long> maxNbPsSubscribers = createNumber("maxNbPsSubscribers", Long.class);

    public final NumberPath<Double> maxNbSimUser = createNumber("maxNbSimUser", Double.class);

    public final NumberPath<Float> maxPagingCapacity = createNumber("maxPagingCapacity", Float.class);

    public final NumberPath<Double> maxPsDLTrput = createNumber("maxPsDLTrput", Double.class);

    public final NumberPath<Double> maxPsULTrput = createNumber("maxPsULTrput", Double.class);

    public final NumberPath<Float> maxTrputKbps = createNumber("maxTrputKbps", Float.class);

    public final NumberPath<Double> maxULTrput = createNumber("maxULTrput", Double.class);

    public final NumberPath<Float> microwaveAvailability = createNumber("microwaveAvailability", Float.class);

    public final NumberPath<Float> minReqAvailabilityOfNodeB = createNumber("minReqAvailabilityOfNodeB", Float.class);

    public final StringPath mscId = createString("mscId");

    public final StringPath mscObjectId = createString("mscObjectId");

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

    public final StringPath netStatusName = createString("netStatusName");

    public final NumberPath<Long> nodeB2RncOptStrategy = createNumber("nodeB2RncOptStrategy", Long.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorName = createString("operatorName");

    public final NumberPath<Long> optParamPopulationSize = createNumber("optParamPopulationSize", Long.class);

    public final NumberPath<Float> overloadThreshold4IslLoad = createNumber("overloadThreshold4IslLoad", Float.class);

    public final NumberPath<Float> overloadThreshold4IubTruput = createNumber("overloadThreshold4IubTruput", Float.class);

    public final BooleanPath permission2ChangeLoops = createBoolean("permission2ChangeLoops");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> psDlTrputKbps100 = createNumber("psDlTrputKbps100", Float.class);

    public final NumberPath<Float> psDlTrputKbps95 = createNumber("psDlTrputKbps95", Float.class);

    public final NumberPath<Float> psDlTrputKbps98 = createNumber("psDlTrputKbps98", Float.class);

    public final StringPath rncSaOptChangeSummary = createString("rncSaOptChangeSummary");

    public final StringPath roleContainer = createString("roleContainer");

    public final StringPath sgsnId = createString("sgsnId");

    public final StringPath sgsnObjectId = createString("sgsnObjectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Float> trafficScaleFactor4Cells = createNumber("trafficScaleFactor4Cells", Float.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvRnc(String variable) {
        super(InvRnc.class, forVariable(variable));
    }

    public QInvRnc(Path<? extends InvRnc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRnc(PathMetadata metadata) {
        super(InvRnc.class, metadata);
    }

}

