package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBGPVpnInstance is a Querydsl query type for BGPVpnInstance
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBGPVpnInstance extends EntityPathBase<BGPVpnInstance> {

    private static final long serialVersionUID = -1482555688L;

    public static final QBGPVpnInstance bGPVpnInstance = new QBGPVpnInstance("bGPVpnInstance");

    public final BooleanPath defaultRoute = createBoolean("defaultRoute");

    public final StringPath id = createString("id");

    public final EnumPath<BGPVpnInstance.BgpPreference> preference = createEnum("preference", BGPVpnInstance.BgpPreference.class);

    public final StringPath preferenceValue = createString("preferenceValue");

    public final StringPath vpnFamilyId = createString("vpnFamilyId");

    public final StringPath vpnName = createString("vpnName");

    public QBGPVpnInstance(String variable) {
        super(BGPVpnInstance.class, forVariable(variable));
    }

    public QBGPVpnInstance(Path<? extends BGPVpnInstance> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBGPVpnInstance(PathMetadata metadata) {
        super(BGPVpnInstance.class, metadata);
    }

}

