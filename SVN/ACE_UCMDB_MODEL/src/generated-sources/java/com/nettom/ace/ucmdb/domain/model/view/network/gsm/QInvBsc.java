package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBsc is a Querydsl query type for InvBsc
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBsc extends EntityPathBase<InvBsc> {

    private static final long serialVersionUID = 1797682544L;

    public static final QInvBsc invBsc = new QInvBsc("invBsc");

    public final NumberPath<Float> amarginThreShold = createNumber("amarginThreShold", Float.class);

    public final NumberPath<Float> aterCsMarginThreShold = createNumber("aterCsMarginThreShold", Float.class);

    public final NumberPath<Long> aterPsGbreqNbPcMChanBsFalloc = createNumber("aterPsGbreqNbPcMChanBsFalloc", Long.class);

    public final NumberPath<Float> avgKbPsPerSubscriber = createNumber("avgKbPsPerSubscriber", Float.class);

    public final NumberPath<Float> avgNberLangPerSub = createNumber("avgNberLangPerSub", Float.class);

    public final NumberPath<Float> blockIngrateOnaInterface = createNumber("blockIngrateOnaInterface", Float.class);

    public final NumberPath<Long> bscSaoptMaxNbChanges = createNumber("bscSaoptMaxNbChanges", Long.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath dType = createString("dType");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gbOverHeadFactor = createNumber("gbOverHeadFactor", Float.class);

    public final NumberPath<Double> gbpsTrafficAggSupported = createNumber("gbpsTrafficAggSupported", Double.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final BooleanPath isLocked = createBoolean("isLocked");

    public final BooleanPath isLockedForSAoptimization = createBoolean("isLockedForSAoptimization");

    public final NumberPath<Float> loadfactor4overloadedalarms = createNumber("loadfactor4overloadedalarms", Float.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Double> maxNbAbisPorts = createNumber("maxNbAbisPorts", Double.class);

    public final NumberPath<Double> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Double.class);

    public final NumberPath<Double> maxNbAterCsPorts = createNumber("maxNbAterCsPorts", Double.class);

    public final NumberPath<Double> maxNbAterPsgbPorts = createNumber("maxNbAterPsgbPorts", Double.class);

    public final NumberPath<Long> maxNBbCchSdCcH = createNumber("maxNBbCchSdCcH", Long.class);

    public final NumberPath<Double> maxNbBts = createNumber("maxNbBts", Double.class);

    public final NumberPath<Double> maxNbCells = createNumber("maxNbCells", Double.class);

    public final NumberPath<Double> maxNbcsSubscribers = createNumber("maxNbcsSubscribers", Double.class);

    public final NumberPath<Double> maxNbE1 = createNumber("maxNbE1", Double.class);

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> maxNbEth = createNumber("maxNbEth", Double.class);

    public final NumberPath<Double> maxNbLapbdChannels = createNumber("maxNbLapbdChannels", Double.class);

    public final NumberPath<Double> maxNbPcuCards = createNumber("maxNbPcuCards", Double.class);

    public final NumberPath<Double> maxNbPsSubscribers = createNumber("maxNbPsSubscribers", Double.class);

    public final NumberPath<Double> maxNbStm = createNumber("maxNbStm", Double.class);

    public final NumberPath<Double> maxNbTrxs = createNumber("maxNbTrxs", Double.class);

    public final NumberPath<Float> maxPagingCapacity = createNumber("maxPagingCapacity", Float.class);

    public final NumberPath<Double> maxTrPut = createNumber("maxTrPut", Double.class);

    public final NumberPath<Double> maxUpLinkThroughPut = createNumber("maxUpLinkThroughPut", Double.class);

    public final StringPath mfsId = createString("mfsId");

    public final StringPath mscId = createString("mscId");

    public final StringPath mscObjectId = createString("mscObjectId");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorName = createString("operatorName");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath roleContainer = createString("roleContainer");

    public final StringPath sgsnId = createString("sgsnId");

    public final StringPath sgsnObjectId = createString("sgsnObjectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final NumberPath<Float> trafficsCaleFactor4Cells = createNumber("trafficsCaleFactor4Cells", Float.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvBsc(String variable) {
        super(InvBsc.class, forVariable(variable));
    }

    public QInvBsc(Path<? extends InvBsc> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBsc(PathMetadata metadata) {
        super(InvBsc.class, metadata);
    }

}

