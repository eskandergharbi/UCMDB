package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVpn is a Querydsl query type for Vpn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVpn extends EntityPathBase<Vpn> {

    private static final long serialVersionUID = -2135759523L;

    public static final QVpn vpn = new QVpn("vpn");

    public final BooleanPath applyLabel = createBoolean("applyLabel");

    public final StringPath assignedBy = createString("assignedBy");

    public final NumberPath<Integer> ceId = createNumber("ceId", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Integer> defaultOffset = createNumber("defaultOffset", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath dumpsScript = createString("dumpsScript");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final EnumPath<Vpn.L2VpnType> l2VpnType = createEnum("l2VpnType", Vpn.L2VpnType.class);

    public final NumberPath<Integer> multiHomingPreference = createNumber("multiHomingPreference", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath owner = createString("owner");

    public final StringPath peerIpAddress = createString("peerIpAddress");

    public final NumberPath<Integer> range = createNumber("range", Integer.class);

    public final StringPath rd = createString("rd");

    public final StringPath rtExport = createString("rtExport");

    public final StringPath rtImport = createString("rtImport");

    public final EnumPath<Vpn.SignalingProtocol> signalingProtocol = createEnum("signalingProtocol", Vpn.SignalingProtocol.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology.class);

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final EnumPath<Vpn.VpnColor> vpncolor = createEnum("vpncolor", Vpn.VpnColor.class);

    public final EnumPath<Vpn.VpnCos> vpncos = createEnum("vpncos", Vpn.VpnCos.class);

    public final StringPath vpndomain = createString("vpndomain");

    public final EnumPath<Vpn.VpnMode> vpnmode = createEnum("vpnmode", Vpn.VpnMode.class);

    public final EnumPath<Vpn.VrfStatus> vrfStatus = createEnum("vrfStatus", Vpn.VrfStatus.class);

    public final NumberPath<Integer> vsiId = createNumber("vsiId", Integer.class);

    public final StringPath zone = createString("zone");

    public QVpn(String variable) {
        super(Vpn.class, forVariable(variable));
    }

    public QVpn(Path<? extends Vpn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVpn(PathMetadata metadata) {
        super(Vpn.class, metadata);
    }

}

