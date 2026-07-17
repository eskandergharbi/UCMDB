package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAdm is a Querydsl query type for Adm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAdm extends EntityPathBase<Adm> {

    private static final long serialVersionUID = -57104413L;

    public static final QAdm adm = new QAdm("adm");

    public final NumberPath<Long> af11MuxRatio = createNumber("af11MuxRatio", Long.class);

    public final NumberPath<Long> af12MuxRatio = createNumber("af12MuxRatio", Long.class);

    public final BooleanPath applyMux = createBoolean("applyMux");

    public final NumberPath<Long> beMuxRatio = createNumber("beMuxRatio", Long.class);

    public final StringPath bgpIp = createString("bgpIp");

    public final BooleanPath enablePW = createBoolean("enablePW");

    public final StringPath id = createString("id");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart> ldpGracefulRestart = createEnum("ldpGracefulRestart", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy> lspTriggerPolicy = createEnum("lspTriggerPolicy", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy.class);

    public final StringPath lsrId = createString("lsrId");

    public final NumberPath<Long> maxE1Vc12CrossConnection = createNumber("maxE1Vc12CrossConnection", Long.class);

    public final NumberPath<Float> maxMbpsSwitching = createNumber("maxMbpsSwitching", Float.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final StringPath md5Password = createString("md5Password");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode> multiplexingMode = createEnum("multiplexingMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode.class);

    public final NumberPath<Float> multiplexingRatio = createNumber("multiplexingRatio", Float.class);

    public final NumberPath<Float> muxParam1 = createNumber("muxParam1", Float.class);

    public final NumberPath<Float> muxParam2 = createNumber("muxParam2", Float.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final BooleanPath ospfRoutingAbility = createBoolean("ospfRoutingAbility");

    public final StringPath preCfg = createString("preCfg");

    public final StringPath prefixListId = createString("prefixListId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath routingTableAbility = createBoolean("routingTableAbility");

    public final StringPath site = createString("site");

    public final BooleanPath staticRoutingAbility = createBoolean("staticRoutingAbility");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode> tunnelMode = createEnum("tunnelMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QAdm(String variable) {
        super(Adm.class, forVariable(variable));
    }

    public QAdm(Path<? extends Adm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAdm(PathMetadata metadata) {
        super(Adm.class, metadata);
    }

}

