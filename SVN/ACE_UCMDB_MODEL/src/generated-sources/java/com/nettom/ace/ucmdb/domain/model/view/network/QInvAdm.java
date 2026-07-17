package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAdm is a Querydsl query type for InvAdm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAdm extends EntityPathBase<InvAdm> {

    private static final long serialVersionUID = 783892315L;

    public static final QInvAdm invAdm = new QInvAdm("invAdm");

    public final StringPath admTypeId = createString("admTypeId");

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Float> af12MuxRatio = createNumber("af12MuxRatio", Float.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Float> beMuxRatio = createNumber("beMuxRatio", Float.class);

    public final StringPath bgPip = createString("bgPip");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final BooleanPath defaultGatewayAbility = createBoolean("defaultGatewayAbility");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final NumberPath<Long> ldpGracefulRestart = createNumber("ldpGracefulRestart", Long.class);

    public final NumberPath<Long> lspTriggerPolicy = createNumber("lspTriggerPolicy", Long.class);

    public final StringPath lsRid = createString("lsRid");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxe1Vc12CrossConnection = createNumber("maxe1Vc12CrossConnection", Long.class);

    public final NumberPath<Long> maxMbpssWitching = createNumber("maxMbpssWitching", Long.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final StringPath md5Password = createString("md5Password");

    public final BooleanPath multiPlexingMode = createBoolean("multiPlexingMode");

    public final NumberPath<Float> multiPlexingRatio = createNumber("multiPlexingRatio", Float.class);

    public final NumberPath<Float> muxPaRam1 = createNumber("muxPaRam1", Float.class);

    public final NumberPath<Float> muxPaRam2 = createNumber("muxPaRam2", Float.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> opticalMuxRatio = createNumber("opticalMuxRatio", Float.class);

    public final BooleanPath ospfRoutingAbility = createBoolean("ospfRoutingAbility");

    public final StringPath preCfg = createString("preCfg");

    public final StringPath prefixListId = createString("prefixListId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath routingTableAbility = createBoolean("routingTableAbility");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath staticRoutingAbility = createBoolean("staticRoutingAbility");

    public final NumberPath<Long> tunnelMode = createNumber("tunnelMode", Long.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeModel = createString("typeModel");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvAdm(String variable) {
        super(InvAdm.class, forVariable(variable));
    }

    public QInvAdm(Path<? extends InvAdm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAdm(PathMetadata metadata) {
        super(InvAdm.class, metadata);
    }

}

