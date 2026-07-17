package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVpnRouterInstance is a Querydsl query type for VpnRouterInstance
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVpnRouterInstance extends EntityPathBase<VpnRouterInstance> {

    private static final long serialVersionUID = -1744584261L;

    public static final QVpnRouterInstance vpnRouterInstance = new QVpnRouterInstance("vpnRouterInstance");

    public final BooleanPath applyLabel = createBoolean("applyLabel");

    public final NumberPath<Integer> ceId = createNumber("ceId", Integer.class);

    public final StringPath commandLine = createString("commandLine");

    public final StringPath dumpsScript = createString("dumpsScript");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> multiHomingPreference = createNumber("multiHomingPreference", Integer.class);

    public final StringPath peerIpaddress = createString("peerIpaddress");

    public final StringPath rd = createString("rd");

    public final StringPath routerId = createString("routerId");

    public final StringPath rtExport = createString("rtExport");

    public final StringPath rtImport = createString("rtImport");

    public final StringPath versionId = createString("versionId");

    public final EnumPath<Vpn.VpnColor> vpncolor = createEnum("vpncolor", Vpn.VpnColor.class);

    public final EnumPath<Vpn.VpnCos> vpncos = createEnum("vpncos", Vpn.VpnCos.class);

    public final StringPath vpndomain = createString("vpndomain");

    public final StringPath vpnId = createString("vpnId");

    public final EnumPath<Vpn.VpnMode> vpnmode = createEnum("vpnmode", Vpn.VpnMode.class);

    public QVpnRouterInstance(String variable) {
        super(VpnRouterInstance.class, forVariable(variable));
    }

    public QVpnRouterInstance(Path<? extends VpnRouterInstance> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVpnRouterInstance(PathMetadata metadata) {
        super(VpnRouterInstance.class, metadata);
    }

}

