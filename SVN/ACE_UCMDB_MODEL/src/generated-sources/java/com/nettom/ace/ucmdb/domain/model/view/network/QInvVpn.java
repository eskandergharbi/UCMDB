package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVpn is a Querydsl query type for InvVpn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVpn extends EntityPathBase<InvVpn> {

    private static final long serialVersionUID = 783912869L;

    public static final QInvVpn invVpn = new QInvVpn("invVpn");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath applyLabel = createBoolean("applyLabel");

    public final StringPath assignedBy = createString("assignedBy");

    public final NumberPath<Integer> ceId = createNumber("ceId", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Integer> defaultOffset = createNumber("defaultOffset", Integer.class);

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.L2VpnType> l2VpnType = createEnum("l2VpnType", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.L2VpnType.class);

    public final NumberPath<Integer> multiHomingPreference = createNumber("multiHomingPreference", Integer.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath owner = createString("owner");

    public final StringPath peerIpAddress = createString("peerIpAddress");

    public final NumberPath<Integer> range = createNumber("range", Integer.class);

    public final StringPath rd = createString("rd");

    public final StringPath rtExport = createString("rtExport");

    public final StringPath rtImport = createString("rtImport");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.SignalingProtocol> signalingProtocol = createEnum("signalingProtocol", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.SignalingProtocol.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor> vpncolor = createEnum("vpncolor", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos> vpncos = createEnum("vpncos", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos.class);

    public final StringPath vpndomain = createString("vpndomain");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode> vpnmode = createEnum("vpnmode", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus> vrfStatus = createEnum("vrfStatus", com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus.class);

    public final NumberPath<Integer> vsiId = createNumber("vsiId", Integer.class);

    public final StringPath zone = createString("zone");

    public QInvVpn(String variable) {
        super(InvVpn.class, forVariable(variable));
    }

    public QInvVpn(Path<? extends InvVpn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVpn(PathMetadata metadata) {
        super(InvVpn.class, metadata);
    }

}

