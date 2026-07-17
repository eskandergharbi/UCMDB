package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRole3GController is a Querydsl query type for Role3GController
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRole3GController extends EntityPathBase<Role3GController> {

    private static final long serialVersionUID = -60775836L;

    public static final QRole3GController role3GController = new QRole3GController("role3GController");

    public final QRnc _super = new QRnc(this);

    //inherited
    public final NumberPath<Long> abisOptimsationLevel = _super.abisOptimsationLevel;

    //inherited
    public final NumberPath<Float> accessNetCsldtdCostAfterOpt = _super.accessNetCsldtdCostAfterOpt;

    //inherited
    public final NumberPath<Float> accessNetCsldtdCostBeforeOpt = _super.accessNetCsldtdCostBeforeOpt;

    //inherited
    public final NumberPath<Integer> availableChannelElementsDownlink = _super.availableChannelElementsDownlink;

    //inherited
    public final NumberPath<Integer> availableChannelElementsUplink = _super.availableChannelElementsUplink;

    //inherited
    public final NumberPath<Float> averageKbpsPerSubscriber = _super.averageKbpsPerSubscriber;

    //inherited
    public final NumberPath<Float> avgNbErlangPerSub = _super.avgNbErlangPerSub;

    //inherited
    public final NumberPath<Float> csDlTrputKbps100 = _super.csDlTrputKbps100;

    //inherited
    public final NumberPath<Float> csDlTrputKbps95 = _super.csDlTrputKbps95;

    //inherited
    public final NumberPath<Float> csDlTrputKbps98 = _super.csDlTrputKbps98;

    //inherited
    public final NumberPath<Float> dlTrputKbps100 = _super.dlTrputKbps100;

    //inherited
    public final NumberPath<Float> dlTrputKbps95 = _super.dlTrputKbps95;

    //inherited
    public final NumberPath<Float> dlTrputKbps98 = _super.dlTrputKbps98;

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = _super.ethVCMapping;

    //inherited
    public final NumberPath<Float> extraIuBandwithForIurTraffic = _super.extraIuBandwithForIurTraffic;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Float> iubTruputBeforeRncOpt = _super.iubTruputBeforeRncOpt;

    //inherited
    public final NumberPath<Float> iuCsOverheadFactor = _super.iuCsOverheadFactor;

    //inherited
    public final NumberPath<Float> iuCsReqTrputKbps = _super.iuCsReqTrputKbps;

    //inherited
    public final NumberPath<Float> iuCsReqTrputKbpsBsAlloc = _super.iuCsReqTrputKbpsBsAlloc;

    //inherited
    public final NumberPath<Float> iuOverheadFactor = _super.iuOverheadFactor;

    //inherited
    public final NumberPath<Float> iuPsOverheadFactor = _super.iuPsOverheadFactor;

    //inherited
    public final NumberPath<Float> iuPsReqTrputKbps = _super.iuPsReqTrputKbps;

    //inherited
    public final NumberPath<Float> iuPsReqTrputKbpsBsAlloc = _super.iuPsReqTrputKbpsBsAlloc;

    //inherited
    public final NumberPath<Float> iuReqTrputKbps = _super.iuReqTrputKbps;

    //inherited
    public final NumberPath<Float> iuReqTrputKbpsBsAlloc = _super.iuReqTrputKbpsBsAlloc;

    //inherited
    public final NumberPath<Float> leasedLineAvailability = _super.leasedLineAvailability;

    //inherited
    public final NumberPath<Float> loadFactor4OverloadedAlarms = _super.loadFactor4OverloadedAlarms;

    //inherited
    public final BooleanPath locked = _super.locked;

    //inherited
    public final BooleanPath lockedForSAoptimization = _super.lockedForSAoptimization;

    //inherited
    public final NumberPath<Long> maxAvailablePort4eachNodeBSite = _super.maxAvailablePort4eachNodeBSite;

    //inherited
    public final NumberPath<Float> maxCsDLTrput = _super.maxCsDLTrput;

    //inherited
    public final NumberPath<Float> maxCsULTrput = _super.maxCsULTrput;

    //inherited
    public final NumberPath<Float> maxDLTrput = _super.maxDLTrput;

    //inherited
    public final NumberPath<Long> maxDsLevelXLinks = _super.maxDsLevelXLinks;

    //inherited
    public final NumberPath<Long> maxDsNodeB4eachNodeBSite = _super.maxDsNodeB4eachNodeBSite;

    //inherited
    public final NumberPath<Float> maxIslLoad = _super.maxIslLoad;

    //inherited
    public final NumberPath<Float> maxIubPerLicense = _super.maxIubPerLicense;

    //inherited
    public final NumberPath<Float> maxIubTrput = _super.maxIubTrput;

    //inherited
    public final NumberPath<Float> maxIubTrputPerES = _super.maxIubTrputPerES;

    //inherited
    public final NumberPath<Float> maxIubTrputPerMS = _super.maxIubTrputPerMS;

    //inherited
    public final NumberPath<Long> maxLevelXHops2NodeB = _super.maxLevelXHops2NodeB;

    //inherited
    public final NumberPath<Long> maxLevelXLinks4eachNodeBSite = _super.maxLevelXLinks4eachNodeBSite;

    //inherited
    public final NumberPath<Long> maxMajorChangeFromExistingTopo = _super.maxMajorChangeFromExistingTopo;

    //inherited
    public final NumberPath<Long> maxNbCells = _super.maxNbCells;

    //inherited
    public final NumberPath<Long> maxNbChanges4LAOpt = _super.maxNbChanges4LAOpt;

    //inherited
    public final NumberPath<Long> maxNbChanges4RAOpt = _super.maxNbChanges4RAOpt;

    //inherited
    public final NumberPath<Long> maxNbChanges4RncSAOpt = _super.maxNbChanges4RncSAOpt;

    //inherited
    public final NumberPath<Long> maxNbChangesPerSubRack = _super.maxNbChangesPerSubRack;

    //inherited
    public final NumberPath<Long> maxNbCsSubscribers = _super.maxNbCsSubscribers;

    //inherited
    public final NumberPath<Float> maxNbErlangs = _super.maxNbErlangs;

    //inherited
    public final NumberPath<Long> maxNbNodeb = _super.maxNbNodeb;

    //inherited
    public final NumberPath<Long> maxNbNodeBInDropInsertChain = _super.maxNbNodeBInDropInsertChain;

    //inherited
    public final NumberPath<Long> maxNbPsSubscribers = _super.maxNbPsSubscribers;

    //inherited
    public final NumberPath<Float> maxNbSimUser = _super.maxNbSimUser;

    //inherited
    public final NumberPath<Float> maxPagingCapacity = _super.maxPagingCapacity;

    //inherited
    public final NumberPath<Float> maxPsDLTrput = _super.maxPsDLTrput;

    //inherited
    public final NumberPath<Float> maxPsULTrput = _super.maxPsULTrput;

    //inherited
    public final NumberPath<Float> maxTrputKbps = _super.maxTrputKbps;

    //inherited
    public final NumberPath<Float> maxULTrput = _super.maxULTrput;

    //inherited
    public final NumberPath<Float> microwaveAvailability = _super.microwaveAvailability;

    //inherited
    public final NumberPath<Float> minReqAvailabilityOfNodeB = _super.minReqAvailabilityOfNodeB;

    //inherited
    public final StringPath msc = _super.msc;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final NumberPath<Long> nbLicense = _super.nbLicense;

    //inherited
    public final NumberPath<Long> nbSimCsUsers100 = _super.nbSimCsUsers100;

    //inherited
    public final NumberPath<Long> nbSimCsUsers95 = _super.nbSimCsUsers95;

    //inherited
    public final NumberPath<Long> nbSimCsUsers98 = _super.nbSimCsUsers98;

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
    public final NumberPath<Long> nbSimUsers100 = _super.nbSimUsers100;

    //inherited
    public final NumberPath<Long> nbSimUsers95 = _super.nbSimUsers95;

    //inherited
    public final NumberPath<Long> nbSimUsers98 = _super.nbSimUsers98;

    //inherited
    public final NumberPath<Long> nbUsedCE100 = _super.nbUsedCE100;

    //inherited
    public final NumberPath<Long> nbUsedCE95 = _super.nbUsedCE95;

    //inherited
    public final NumberPath<Long> nbUsedCE98 = _super.nbUsedCE98;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.NodeB2RncOptStrategy> nodeB2RncOptStrategy = _super.nodeB2RncOptStrategy;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final StringPath operator = _super.operator;

    //inherited
    public final NumberPath<Long> optParamPopulationSize = _super.optParamPopulationSize;

    //inherited
    public final NumberPath<Float> overloadThreshold4IslLoad = _super.overloadThreshold4IslLoad;

    //inherited
    public final NumberPath<Float> overloadThreshold4IubTruput = _super.overloadThreshold4IubTruput;

    //inherited
    public final BooleanPath permission2ChangeLoops = _super.permission2ChangeLoops;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Float> psDlTrputKbps100 = _super.psDlTrputKbps100;

    //inherited
    public final NumberPath<Float> psDlTrputKbps95 = _super.psDlTrputKbps95;

    //inherited
    public final NumberPath<Float> psDlTrputKbps98 = _super.psDlTrputKbps98;

    //inherited
    public final StringPath rncSaOptChangeSummary = _super.rncSaOptChangeSummary;

    public final StringPath roleContainer = createString("roleContainer");

    //inherited
    public final StringPath sgsn = _super.sgsn;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final BooleanPath supportsHsdpa = _super.supportsHsdpa;

    //inherited
    public final NumberPath<Float> trafficScaleFactor4Cells = _super.trafficScaleFactor4Cells;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QRole3GController(String variable) {
        super(Role3GController.class, forVariable(variable));
    }

    public QRole3GController(Path<? extends Role3GController> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRole3GController(PathMetadata metadata) {
        super(Role3GController.class, metadata);
    }

}

