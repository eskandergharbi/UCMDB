package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBGPVpnInstanceRecord is a Querydsl query type for BGPVpnInstanceRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBGPVpnInstanceRecord extends EntityPathBase<BGPVpnInstanceRecord> {

    private static final long serialVersionUID = 1301861705L;

    public static final QBGPVpnInstanceRecord bGPVpnInstanceRecord = new QBGPVpnInstanceRecord("bGPVpnInstanceRecord");

    public final StringPath id = createString("id");

    public final StringPath med = createString("med");

    public final StringPath processId = createString("processId");

    public final StringPath routePolicy = createString("routePolicy");

    public final EnumPath<BGPRoutingProtocol.RoutingProtocolEnum> routeProtocol = createEnum("routeProtocol", BGPRoutingProtocol.RoutingProtocolEnum.class);

    public final StringPath vpnInstanceId = createString("vpnInstanceId");

    public QBGPVpnInstanceRecord(String variable) {
        super(BGPVpnInstanceRecord.class, forVariable(variable));
    }

    public QBGPVpnInstanceRecord(Path<? extends BGPVpnInstanceRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBGPVpnInstanceRecord(PathMetadata metadata) {
        super(BGPVpnInstanceRecord.class, metadata);
    }

}

