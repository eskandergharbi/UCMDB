package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVersion is a Querydsl query type for Version
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVersion extends EntityPathBase<Version> {

    private static final long serialVersionUID = -2021652591L;

    public static final QVersion version = new QVersion("version");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final NumberPath<Float> allocPoolScaleFactorA = createNumber("allocPoolScaleFactorA", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorAbis = createNumber("allocPoolScaleFactorAbis", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorAterCs = createNumber("allocPoolScaleFactorAterCs", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorAterPsGb = createNumber("allocPoolScaleFactorAterPsGb", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorGb = createNumber("allocPoolScaleFactorGb", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorIu = createNumber("allocPoolScaleFactorIu", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorIub = createNumber("allocPoolScaleFactorIub", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorIuCs = createNumber("allocPoolScaleFactorIuCs", Float.class);

    public final NumberPath<Float> allocPoolScaleFactorIuPs = createNumber("allocPoolScaleFactorIuPs", Float.class);

    public final BooleanPath applyCircuit = createBoolean("applyCircuit");

    public final NumberPath<Long> btsVlanHigherBound = createNumber("btsVlanHigherBound", Long.class);

    public final NumberPath<Long> btsVlanLowerBound = createNumber("btsVlanLowerBound", Long.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath codingSchemeDistDataFile1800 = createString("codingSchemeDistDataFile1800");

    public final StringPath codingSchemeDistDataFile900 = createString("codingSchemeDistDataFile900");

    public final StringPath cqi2TBSMappingTableFile = createString("cqi2TBSMappingTableFile");

    public final StringPath cqiDistDataFile = createString("cqiDistDataFile");

    public final BooleanPath defaultVersion = createBoolean("defaultVersion");

    public final StringPath dimQoSTarget4Bscs = createString("dimQoSTarget4Bscs");

    public final StringPath dimQoSTarget4Btss = createString("dimQoSTarget4Btss");

    public final StringPath dimQoSTarget4Ggsns = createString("dimQoSTarget4Ggsns");

    public final StringPath dimQoSTarget4Mfss = createString("dimQoSTarget4Mfss");

    public final StringPath dimQoSTarget4NodeBs = createString("dimQoSTarget4NodeBs");

    public final StringPath dimQoSTarget4Rncs = createString("dimQoSTarget4Rncs");

    public final StringPath dimQoSTarget4Sgsns = createString("dimQoSTarget4Sgsns");

    public final StringPath dimQoSTarget4ThreeGCells = createString("dimQoSTarget4ThreeGCells");

    public final StringPath dimQoSTarget4Traus = createString("dimQoSTarget4Traus");

    public final NumberPath<Float> dispersionMargin = createNumber("dispersionMargin", Float.class);

    public final BooleanPath emptyBeforeUpdate = createBoolean("emptyBeforeUpdate");

    public final NumberPath<Long> ENodeBVlanHigherBound = createNumber("ENodeBVlanHigherBound", Long.class);

    public final NumberPath<Long> eNodeBVlanHigherBound = createNumber("eNodeBVlanHigherBound", Long.class);

    public final NumberPath<Long> ENodeBVlanLowerBound = createNumber("ENodeBVlanLowerBound", Long.class);

    public final NumberPath<Long> eNodeBVlanLowerBound = createNumber("eNodeBVlanLowerBound", Long.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath gsmKeepTogetherCellClusters = createString("gsmKeepTogetherCellClusters");

    public final StringPath gsmNationalRoamingArea = createString("gsmNationalRoamingArea");

    public final StringPath handoverMatrix4GsmCells = createString("handoverMatrix4GsmCells");

    public final StringPath handoverMatrix4ThreeGCells = createString("handoverMatrix4ThreeGCells");

    public final StringPath id = createString("id");

    public final NumberPath<Long> idNumber = createNumber("idNumber", Long.class);

    public final BooleanPath initialized = createBoolean("initialized");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lastCsSimulationDate = createString("lastCsSimulationDate");

    public final StringPath lockedBscs4OptimiseBscSas = createString("lockedBscs4OptimiseBscSas");

    public final StringPath lockedBtss4OptimiseBscSas = createString("lockedBtss4OptimiseBscSas");

    public final StringPath lockedNbs4OptimiseRncSas = createString("lockedNbs4OptimiseRncSas");

    public final StringPath lockedRncs4OptimiseRncSas = createString("lockedRncs4OptimiseRncSas");

    public final BooleanPath mainVersion = createBoolean("mainVersion");

    public final NumberPath<Float> maxAcceptCongDurationA = createNumber("maxAcceptCongDurationA", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationAbis = createNumber("maxAcceptCongDurationAbis", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationAterCs = createNumber("maxAcceptCongDurationAterCs", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationAterPsGb = createNumber("maxAcceptCongDurationAterPsGb", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationGb = createNumber("maxAcceptCongDurationGb", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationIu = createNumber("maxAcceptCongDurationIu", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationIub = createNumber("maxAcceptCongDurationIub", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationIuCs = createNumber("maxAcceptCongDurationIuCs", Float.class);

    public final NumberPath<Float> maxAcceptCongDurationIuPs = createNumber("maxAcceptCongDurationIuPs", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersFor3GCells = createNumber("maxNbCsSubscribersFor3GCells", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersFor3GLA = createNumber("maxNbCsSubscribersFor3GLA", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersFor3GMsc = createNumber("maxNbCsSubscribersFor3GMsc", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForBsc = createNumber("maxNbCsSubscribersForBsc", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForBts = createNumber("maxNbCsSubscribersForBts", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForGsmCells = createNumber("maxNbCsSubscribersForGsmCells", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForGsmLA = createNumber("maxNbCsSubscribersForGsmLA", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForGsmMsc = createNumber("maxNbCsSubscribersForGsmMsc", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForNodeB = createNumber("maxNbCsSubscribersForNodeB", Float.class);

    public final NumberPath<Float> maxNbCsSubscribersForRnc = createNumber("maxNbCsSubscribersForRnc", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersFor3GCells = createNumber("maxNbPsSubscribersFor3GCells", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersFor3GGgsn = createNumber("maxNbPsSubscribersFor3GGgsn", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersFor3GRA = createNumber("maxNbPsSubscribersFor3GRA", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersFor3GSgsn = createNumber("maxNbPsSubscribersFor3GSgsn", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForBsc = createNumber("maxNbPsSubscribersForBsc", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForBts = createNumber("maxNbPsSubscribersForBts", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForGsmCells = createNumber("maxNbPsSubscribersForGsmCells", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForGsmGgsn = createNumber("maxNbPsSubscribersForGsmGgsn", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForGsmRA = createNumber("maxNbPsSubscribersForGsmRA", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForGsmSgsn = createNumber("maxNbPsSubscribersForGsmSgsn", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForNodeB = createNumber("maxNbPsSubscribersForNodeB", Float.class);

    public final NumberPath<Float> maxNbPsSubscribersForRnc = createNumber("maxNbPsSubscribersForRnc", Float.class);

    public final StringPath mcc = createString("mcc");

    public final StringPath mnc = createString("mnc");

    public final NumberPath<Float> mobilityThresholdFor3GCell = createNumber("mobilityThresholdFor3GCell", Float.class);

    public final NumberPath<Float> mobilityThresholdFor3GLA = createNumber("mobilityThresholdFor3GLA", Float.class);

    public final NumberPath<Float> mobilityThresholdFor3GRA = createNumber("mobilityThresholdFor3GRA", Float.class);

    public final NumberPath<Float> mobilityThresholdForBsc = createNumber("mobilityThresholdForBsc", Float.class);

    public final NumberPath<Float> mobilityThresholdForBts = createNumber("mobilityThresholdForBts", Float.class);

    public final NumberPath<Float> mobilityThresholdForGgsn = createNumber("mobilityThresholdForGgsn", Float.class);

    public final NumberPath<Float> mobilityThresholdForGsmCell = createNumber("mobilityThresholdForGsmCell", Float.class);

    public final NumberPath<Float> mobilityThresholdForGsmLA = createNumber("mobilityThresholdForGsmLA", Float.class);

    public final NumberPath<Float> mobilityThresholdForGsmRA = createNumber("mobilityThresholdForGsmRA", Float.class);

    public final NumberPath<Float> mobilityThresholdForMfs = createNumber("mobilityThresholdForMfs", Float.class);

    public final NumberPath<Float> mobilityThresholdForMsc = createNumber("mobilityThresholdForMsc", Float.class);

    public final NumberPath<Float> mobilityThresholdForNodeB = createNumber("mobilityThresholdForNodeB", Float.class);

    public final NumberPath<Float> mobilityThresholdForRnc = createNumber("mobilityThresholdForRnc", Float.class);

    public final NumberPath<Float> mobilityThresholdForSgsn = createNumber("mobilityThresholdForSgsn", Float.class);

    public final NumberPath<Float> mobilityThresholdForTrau = createNumber("mobilityThresholdForTrau", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath network = createString("network");

    public final NumberPath<Long> nodeBVlanHigherBound = createNumber("nodeBVlanHigherBound", Long.class);

    public final NumberPath<Long> nodeBVlanLowerBound = createNumber("nodeBVlanLowerBound", Long.class);

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> opticalSafetyAndRepairMargin = createNumber("opticalSafetyAndRepairMargin", Float.class);

    public final StringPath performanceCurves4Edge1800Mhz = createString("performanceCurves4Edge1800Mhz");

    public final StringPath performanceCurves4Edge900Mhz = createString("performanceCurves4Edge900Mhz");

    public final StringPath performanceCurves4Gprs1800Mhz = createString("performanceCurves4Gprs1800Mhz");

    public final StringPath performanceCurves4Gprs900Mhz = createString("performanceCurves4Gprs900Mhz");

    public final BooleanPath readOnly = createBoolean("readOnly");

    public final StringPath routingTableSource = createString("routingTableSource");

    public final BooleanPath show_95_98_100_Values = createBoolean("show_95_98_100_Values");

    public final NumberPath<Long> spareNbPcmChanDIThreshold = createNumber("spareNbPcmChanDIThreshold", Long.class);

    public final NumberPath<Float> spareTrputDIThreshold = createNumber("spareTrputDIThreshold", Float.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath threeGBestServerDataFile = createString("threeGBestServerDataFile");

    public final StringPath threeGCOverIDataFile = createString("threeGCOverIDataFile");

    public final StringPath threeGKeepTogetherCellClusters = createString("threeGKeepTogetherCellClusters");

    public final StringPath threeGNationalRoamingArea = createString("threeGNationalRoamingArea");

    public final StringPath twoGBestServerDataFile1800Mhz = createString("twoGBestServerDataFile1800Mhz");

    public final StringPath twoGBestServerDataFile900Mhz = createString("twoGBestServerDataFile900Mhz");

    public final StringPath twoGCOverIDataFile1800Mhz = createString("twoGCOverIDataFile1800Mhz");

    public final StringPath twoGCOverIDataFile900Mhz = createString("twoGCOverIDataFile900Mhz");

    public final BooleanPath updatableByImporter = createBoolean("updatableByImporter");

    public final StringPath versionTech = createString("versionTech");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.VersionType> versionType = createEnum("versionType", com.nettom.ace.ucmdb.domain.model.VersionType.class);

    public QVersion(String variable) {
        super(Version.class, forVariable(variable));
    }

    public QVersion(Path<? extends Version> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVersion(PathMetadata metadata) {
        super(Version.class, metadata);
    }

}

