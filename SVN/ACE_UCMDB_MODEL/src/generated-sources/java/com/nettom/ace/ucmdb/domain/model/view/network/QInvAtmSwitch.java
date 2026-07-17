package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAtmSwitch is a Querydsl query type for InvAtmSwitch
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAtmSwitch extends EntityPathBase<InvAtmSwitch> {

    private static final long serialVersionUID = 148406367L;

    public static final QInvAtmSwitch invAtmSwitch = new QInvAtmSwitch("invAtmSwitch");

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final StringPath bgpIp = createString("bgpIp");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final NumberPath<Float> defaultGatewayAbility = createNumber("defaultGatewayAbility", Float.class);

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final NumberPath<Long> ldpgRaceFulRestart = createNumber("ldpgRaceFulRestart", Long.class);

    public final NumberPath<Long> lspTriggerPolicy = createNumber("lspTriggerPolicy", Long.class);

    public final StringPath lsrId = createString("lsrId");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxe1Vc12CrossConnection = createNumber("maxe1Vc12CrossConnection", Long.class);

    public final NumberPath<Long> maxMbPsSwitching = createNumber("maxMbPsSwitching", Long.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final StringPath md5Password = createString("md5Password");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode> multiplexingMode = createEnum("multiplexingMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode.class);

    public final NumberPath<Float> multiplexingRatio = createNumber("multiplexingRatio", Float.class);

    public final NumberPath<Float> muxParam1 = createNumber("muxParam1", Float.class);

    public final NumberPath<Float> muxParam2 = createNumber("muxParam2", Float.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final BooleanPath ospfRoutingAbility = createBoolean("ospfRoutingAbility");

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

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvAtmSwitch(String variable) {
        super(InvAtmSwitch.class, forVariable(variable));
    }

    public QInvAtmSwitch(Path<? extends InvAtmSwitch> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAtmSwitch(PathMetadata metadata) {
        super(InvAtmSwitch.class, metadata);
    }

}

