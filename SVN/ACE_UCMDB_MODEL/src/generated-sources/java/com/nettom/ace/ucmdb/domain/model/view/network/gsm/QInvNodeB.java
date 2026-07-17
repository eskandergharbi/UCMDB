package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNodeB is a Querydsl query type for InvNodeB
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNodeB extends EntityPathBase<InvNodeB> {

    private static final long serialVersionUID = 1007039038L;

    public static final QInvNodeB invNodeB = new QInvNodeB("invNodeB");

    public final NumberPath<Integer> availableCesPerCellIndl = createNumber("availableCesPerCellIndl", Integer.class);

    public final NumberPath<Integer> availableCesPerCellinDownLink = createNumber("availableCesPerCellinDownLink", Integer.class);

    public final NumberPath<Integer> availableCesPerCellInul = createNumber("availableCesPerCellInul", Integer.class);

    public final NumberPath<Integer> availableCesPerCellinUpLink = createNumber("availableCesPerCellinUpLink", Integer.class);

    public final NumberPath<Float> bestEffortActualDemandsMbps = createNumber("bestEffortActualDemandsMbps", Float.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final NumberPath<Float> controlActualDemandsMbps = createNumber("controlActualDemandsMbps", Float.class);

    public final NumberPath<Float> csIubTrPut100 = createNumber("csIubTrPut100", Float.class);

    public final NumberPath<Float> csIubTrPut95 = createNumber("csIubTrPut95", Float.class);

    public final NumberPath<Float> csIubTrPut98 = createNumber("csIubTrPut98", Float.class);

    public final NumberPath<Float> csIubTrPutAvg = createNumber("csIubTrPutAvg", Float.class);

    public final NumberPath<Float> csIubTrputKbps = createNumber("csIubTrputKbps", Float.class);

    public final NumberPath<Float> csIubTrPutMin = createNumber("csIubTrPutMin", Float.class);

    public final NumberPath<Float> csIubTrPutStd = createNumber("csIubTrPutStd", Float.class);

    public final StringPath dType = createString("dType");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVcMapping = createEnum("ethVcMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final NumberPath<Float> hsdPaIubTrPut100 = createNumber("hsdPaIubTrPut100", Float.class);

    public final NumberPath<Float> hsdPaIubTrPut95 = createNumber("hsdPaIubTrPut95", Float.class);

    public final NumberPath<Float> hsdPaIubTrPut98 = createNumber("hsdPaIubTrPut98", Float.class);

    public final NumberPath<Float> hsdpaIubTrputKbps = createNumber("hsdpaIubTrputKbps", Float.class);

    public final BooleanPath hsupaenabled = createBoolean("hsupaenabled");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Float> interactiveActualDemandsMbps = createNumber("interactiveActualDemandsMbps", Float.class);

    public final NumberPath<Float> iUbOverHeadFactor = createNumber("iUbOverHeadFactor", Float.class);

    public final StringPath jvco = createString("jvco");

    public final NumberPath<Float> loadFactor4Dimensioning = createNumber("loadFactor4Dimensioning", Float.class);

    public final NumberPath<Float> loadFactor4OverloadedAlarms = createNumber("loadFactor4OverloadedAlarms", Float.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Integer> maxAvailableChannelDownlink = createNumber("maxAvailableChannelDownlink", Integer.class);

    public final NumberPath<Integer> maxAvailableChannelUplink = createNumber("maxAvailableChannelUplink", Integer.class);

    public final NumberPath<Float> maxCsdltrPut = createNumber("maxCsdltrPut", Float.class);

    public final NumberPath<Float> maxCsultrPut = createNumber("maxCsultrPut", Float.class);

    public final NumberPath<Float> maxDltrPut = createNumber("maxDltrPut", Float.class);

    public final NumberPath<Float> maxHsdPatrPut100 = createNumber("maxHsdPatrPut100", Float.class);

    public final NumberPath<Float> maxHsdPatrPut95 = createNumber("maxHsdPatrPut95", Float.class);

    public final NumberPath<Float> maxHsdPatrPut98 = createNumber("maxHsdPatrPut98", Float.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Integer> maxNbCsUsersSupp = createNumber("maxNbCsUsersSupp", Integer.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Integer> maxNbPsUsersSupp = createNumber("maxNbPsUsersSupp", Integer.class);

    public final NumberPath<Float> maxPsdltrPut = createNumber("maxPsdltrPut", Float.class);

    public final NumberPath<Float> maxPsultrPut = createNumber("maxPsultrPut", Float.class);

    public final NumberPath<Float> maxRtwpPerCell = createNumber("maxRtwpPerCell", Float.class);

    public final NumberPath<Float> maxTransmitPower = createNumber("maxTransmitPower", Float.class);

    public final NumberPath<Float> maxTransmitPowerPerCell = createNumber("maxTransmitPowerPerCell", Float.class);

    public final NumberPath<Float> maxTrPower = createNumber("maxTrPower", Float.class);

    public final NumberPath<Float> maxTrPowerPerCell = createNumber("maxTrPowerPerCell", Float.class);

    public final NumberPath<Float> maxUltrPut = createNumber("maxUltrPut", Float.class);

    public final BooleanPath mimoenabled = createBoolean("mimoenabled");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath oamIp = createString("oamIp");

    public final StringPath objectId = createString("objectId");

    public final StringPath oldRnc = createString("oldRnc");

    public final StringPath operatorName = createString("operatorName");

    public final StringPath parentNodeId = createString("parentNodeId");

    public final StringPath parentNodeObjectId = createString("parentNodeObjectId");

    public final NumberPath<Float> priorityActualDemandsMbps = createNumber("priorityActualDemandsMbps", Float.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath qam64enabled = createBoolean("qam64enabled");

    public final NumberPath<Float> realTimeActualDemandsMbps = createNumber("realTimeActualDemandsMbps", Float.class);

    public final StringPath roleContainer = createString("roleContainer");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath supportshspda = createBoolean("supportshspda");

    public final NumberPath<Float> totalIubTrPut100 = createNumber("totalIubTrPut100", Float.class);

    public final NumberPath<Float> totalIubTrPut95 = createNumber("totalIubTrPut95", Float.class);

    public final NumberPath<Float> totalIubTrPut98 = createNumber("totalIubTrPut98", Float.class);

    public final NumberPath<Float> totalIubTrPutAvg = createNumber("totalIubTrPutAvg", Float.class);

    public final NumberPath<Float> totalIubTrPutMin = createNumber("totalIubTrPutMin", Float.class);

    public final NumberPath<Float> totalIubTrPutStd = createNumber("totalIubTrPutStd", Float.class);

    public final NumberPath<Float> trafficKbpsAverage = createNumber("trafficKbpsAverage", Float.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeModel = createString("typeModel");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvNodeB(String variable) {
        super(InvNodeB.class, forVariable(variable));
    }

    public QInvNodeB(Path<? extends InvNodeB> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNodeB(PathMetadata metadata) {
        super(InvNodeB.class, metadata);
    }

}

