package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvEthernetSwitch is a Querydsl query type for InvEthernetSwitch
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvEthernetSwitch extends EntityPathBase<InvEthernetSwitch> {

    private static final long serialVersionUID = 361711258L;

    public static final QInvEthernetSwitch invEthernetSwitch = new QInvEthernetSwitch("invEthernetSwitch");

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final StringPath bgpIp = createString("bgpIp");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final StringPath ethernetSwitchTypeId = createString("ethernetSwitchTypeId");

    public final BooleanPath ethOverMlppp = createBoolean("ethOverMlppp");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping> ethVCMapping = createEnum("ethVCMapping", com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart> ldpGracefulRestart = createEnum("ldpGracefulRestart", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy> lspTriggerPolicy = createEnum("lspTriggerPolicy", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy.class);

    public final StringPath lsrId = createString("lsrId");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxe1Vc12CrossConnection = createNumber("maxe1Vc12CrossConnection", Long.class);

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

    public final NumberPath<Float> powerThreShold = createNumber("powerThreShold", Float.class);

    public final StringPath prefixListId = createString("prefixListId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath routingTableAbility = createBoolean("routingTableAbility");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath staticRoutingAbility = createBoolean("staticRoutingAbility");

    public final NumberPath<Float> totalPower = createNumber("totalPower", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode> tunnelMode = createEnum("tunnelMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode.class);

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvEthernetSwitch(String variable) {
        super(InvEthernetSwitch.class, forVariable(variable));
    }

    public QInvEthernetSwitch(Path<? extends InvEthernetSwitch> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvEthernetSwitch(PathMetadata metadata) {
        super(InvEthernetSwitch.class, metadata);
    }

}

